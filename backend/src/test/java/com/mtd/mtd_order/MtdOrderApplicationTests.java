package com.mtd.mtd_order;

import com.mtd.mtd_order.dto.detail.DetailCreateDTO;
import com.mtd.mtd_order.dto.mtdOrder.OrderCreateDTO;
import com.mtd.mtd_order.dto.product.ProductCreateDTO;
import com.mtd.mtd_order.model.Company;
import com.mtd.mtd_order.model.MtdOrder;
import com.mtd.mtd_order.repository.CompanyRepository;
import com.mtd.mtd_order.service.OrderService;
import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class MtdOrderApplicationTests {

	@Autowired
	private OrderService orderService;

	@Autowired
	private CompanyRepository companyRepository;

	@Autowired
	private MockMvc mockMvc;

	@Test
	void contextLoads() {
	}

	@Test
	@Transactional
	void createsAnOrderWithServerOwnedFieldsAndPersistsItsChildren() {
		Company company = companyRepository.findById(1L).orElseThrow();
		OrderCreateDTO request = new OrderCreateDTO(
				"Spring campaign",
				"Lieferant direkt",
				LocalDate.of(2026, 10, 1),
				true,
				List.of(new ProductCreateDTO("T-Shirt", "TS-1", "Blue", "L", 5)),
				List.of(new DetailCreateDTO("1", "Front print", "White")));

		MtdOrder order = orderService.create(request, company, Map.of());

		// Sequences are not rolled back between tests, so only the lower bound is stable.
		assertThat(order.getId()).isGreaterThanOrEqualTo(10000L);
		assertThat(order.getCommissionNumber()).isEqualTo("TS-0002");
		assertThat(order.getOrigin()).isEqualTo("Lieferant direkt");
		assertThat(order.getStatus().name()).isEqualTo("OPEN");
		assertThat(order.getCreationDate()).isNotNull();
		assertThat(order.getProducts()).singleElement().satisfies(product -> assertThat(product.getOrder()).isSameAs(order));
		assertThat(order.getDetails()).singleElement().satisfies(detail -> assertThat(detail.getOrder()).isSameAs(order));
	}

	@Test
	@Transactional
	@WithUserDetails("user2")
	void uploadsDetailFilesAsMultipartAndDownloadsThemAgain() throws Exception {
		String orderJson = """
				{"commission":"Upload test","origin":"Kunde bringt Ware","deliveryDate":"2026-10-01",
				 "strictDeliveryDate":false,
				 "products":[{"name":"Hoodie","articleNumber":"H-1","color":"Black","size":"M","amount":3}],
				 "details":[{"position":"1","comment":"Logo","color":"White"}]}
				""";
		MockMultipartFile orderPart = new MockMultipartFile("order", "", MediaType.APPLICATION_JSON_VALUE,
				orderJson.getBytes(StandardCharsets.UTF_8));
		byte[] logo = new byte[]{(byte) 0x89, 'P', 'N', 'G', 1, 2, 3};
		MockMultipartFile referenceImage = new MockMultipartFile("referenceImage-0", "logö.png", "image/png", logo);

		String response = mockMvc.perform(multipart("/api/orders").file(orderPart).file(referenceImage))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.order.commissionNumber").value("ID-0002"))
				.andExpect(jsonPath("$.order.origin").value("Kunde bringt Ware"))
				.andExpect(jsonPath("$.details[0].hasReferenceImage").value(true))
				.andExpect(jsonPath("$.details[0].referenceImageFilename").value("logö.png"))
				.andExpect(jsonPath("$.details[0].hasProof").value(false))
				.andReturn().getResponse().getContentAsString(StandardCharsets.UTF_8);
		Number detailId = JsonPath.read(response, "$.details[0].id");

		mockMvc.perform(get("/api/orders/details/{id}/files/reference-image", detailId.longValue()))
				.andExpect(status().isOk())
				.andExpect(content().contentType("image/png"))
				.andExpect(header().string("Content-Disposition", containsString("filename*=UTF-8''log%C3%B6.png")))
				.andExpect(content().bytes(logo));

		mockMvc.perform(get("/api/orders/details/{id}/files/proof", detailId.longValue()))
				.andExpect(status().isNotFound());
	}

}
