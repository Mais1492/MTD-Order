package com.mtd.mtd_order.controller;

import com.mtd.mtd_order.dto.mtdOrder.OrderCreateDTO;
import com.mtd.mtd_order.dto.mtdOrder.OrderDTO;
import com.mtd.mtd_order.dto.mtdOrder.OrderDetailDTO;
import com.mtd.mtd_order.enums.OrderStatus;
import com.mtd.mtd_order.enums.Role;
import com.mtd.mtd_order.mapper.OrderMapper;
import com.mtd.mtd_order.model.MtdOrder;
import com.mtd.mtd_order.model.MtdUser;
import com.mtd.mtd_order.model.Detail;
import com.mtd.mtd_order.exception.ResourceNotFoundException;
import com.mtd.mtd_order.service.DetailService;
import com.mtd.mtd_order.service.OrderService;
import com.mtd.mtd_order.service.UserService;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.Map;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.MediaType;
import org.springframework.http.ContentDisposition;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;


/**
 * REST controller for managing orders.
 */
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;
    private final UserService userService;
    private final OrderMapper orderMapper;
    private final DetailService detailService;


    public OrderController(OrderService orderService, UserService userService, OrderMapper orderMapper,
                           DetailService detailService) {
        this.orderService = orderService;
        this.userService = userService;
        this.orderMapper = orderMapper;
        this.detailService = detailService;
    }

    /** Creates an order without file attachments. */
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<OrderDetailDTO> createJson(
            @Valid @RequestBody OrderCreateDTO createDTO,
            @AuthenticationPrincipal UserDetails userDetails) {
        return createOrder(createDTO, userDetails, Map.of());
    }

    /** Creates an order and attaches files named referenceImage-{index} or proof-{index}. */
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<OrderDetailDTO> createMultipart(
            @Valid @RequestPart("order") OrderCreateDTO createDTO,
            MultipartHttpServletRequest multipartRequest,
            @AuthenticationPrincipal UserDetails userDetails) {
        return createOrder(createDTO, userDetails, multipartRequest.getFileMap());
    }

    private ResponseEntity<OrderDetailDTO> createOrder(OrderCreateDTO createDTO, UserDetails userDetails,
                                                         Map<String, MultipartFile> files) {
        MtdUser user = userService.getByUserUsername(userDetails.getUsername());
        MtdOrder order = orderService.create(createDTO, user.getCompany(), files);

        return ResponseEntity.status(HttpStatus.CREATED).body(orderMapper.toDetailDTO(order));
    }

    /**
     * Retrieves an order by id.
     *
     * @param id id of the order to retrieve
     *
     * @return a ResponseEntity containing the order and HTTP status.
     */
    @GetMapping("/{id}")
    public ResponseEntity<OrderDetailDTO> get(
            @PathVariable(value = "id") Long id,
            @AuthenticationPrincipal UserDetails userDetails) {

        MtdOrder order = orderService.get(id);
        MtdUser user = userService.getByUserUsername(userDetails.getUsername());
        assertCanAccess(order, user);

        return ResponseEntity.ok(orderMapper.toDetailDTO(order));
    }

    /** Downloads an uploaded detail file for an order visible to the authenticated user. */
    @GetMapping("/details/{detailId}/files/{fileType}")
    public ResponseEntity<byte[]> downloadDetailFile(@PathVariable("detailId") Long detailId,
                                                      @PathVariable("fileType") String fileType,
                                                      @AuthenticationPrincipal UserDetails userDetails) {
        Detail detail = detailService.get(detailId);
        assertCanAccess(detail.getOrder(), userService.getByUserUsername(userDetails.getUsername()));

        boolean isReferenceImage = "reference-image".equals(fileType);
        boolean isProof = "proof".equals(fileType);
        if (!isReferenceImage && !isProof) {
            throw new ResourceNotFoundException("File type not found: " + fileType);
        }

        byte[] content = isReferenceImage ? detail.getReferenceImage() : detail.getProof();
        String filename = isReferenceImage ? detail.getReferenceImageFilename() : detail.getProofFilename();
        String contentType = isReferenceImage ? detail.getReferenceImageContentType() : detail.getProofContentType();
        if (content == null || content.length == 0) {
            throw new ResourceNotFoundException("No file was uploaded for this detail");
        }

        MediaType mediaType;
        try {
            mediaType = contentType == null ? MediaType.APPLICATION_OCTET_STREAM : MediaType.parseMediaType(contentType);
        } catch (IllegalArgumentException ignored) {
            mediaType = MediaType.APPLICATION_OCTET_STREAM;
        }
        String safeFilename = filename == null || filename.isBlank() ? fileType : filename;
        return ResponseEntity.ok()
                .contentType(mediaType)
                .contentLength(content.length)
                .header("Content-Disposition", ContentDisposition.attachment()
                        .filename(safeFilename, StandardCharsets.UTF_8).build().toString())
                .body(content);
    }

    /** Deletes an open order visible to the authenticated user. */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id,
                                       @AuthenticationPrincipal UserDetails userDetails) {
        MtdOrder order = orderService.get(id);
        assertCanAccess(order, userService.getByUserUsername(userDetails.getUsername()));
        orderService.delete(order);
        return ResponseEntity.noContent().build();
    }


    /** Lists orders visible to the authenticated user, optionally filtered by status. */
    @GetMapping
    public ResponseEntity<List<OrderDTO>> getOrdersForUserByStatus(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam(name = "status", required = false) String... status) {

        Set<OrderStatus> statusEnums = null;
        if (status != null && status.length > 0 ) {
            statusEnums = Arrays.stream(status)
                    .map(OrderStatus::valueOf)
                    .collect(Collectors.toSet());
        }

        MtdUser user = userService.getByUserUsername(userDetails.getUsername());
        List<MtdOrder> orders;

        if (user.getRole() == Role.ADMIN) {
            orders = orderService.getAllByStatus(statusEnums);
        } else {
            orders = orderService.getAllByCompanyIdAndStatus(user.getCompany().getId(), statusEnums);
        }

        return ResponseEntity.ok(orders.stream().map(orderMapper::toDTO).toList());
    }

    private void assertCanAccess(MtdOrder order, MtdUser user) {
        if (user.getRole() != Role.ADMIN && !order.getCompany().getId().equals(user.getCompany().getId())) {
            throw new AccessDeniedException("You do not have access to this order");
        }
    }
}
