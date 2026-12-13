package com.mtd.mtd_order.mapper;

import com.mtd.mtd_order.dto.mtdOrder.OrderDTO;
import com.mtd.mtd_order.dto.mtdOrder.OrderDetailDTO;
import com.mtd.mtd_order.model.MtdOrder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

// "uses" makes MapStruct delegate to DetailMapper (which computes hasReferenceImage/hasProof)
// instead of generating its own detail mapping that always reports false.
@Mapper(componentModel = "spring", uses = {DetailMapper.class, ProductMapper.class})
public interface OrderMapper {

    @Mapping(target = "companyName", source = "company.name")
    OrderDTO toDTO(MtdOrder order);

    @Mapping(target = "order", source = "order") // Map MtdOrder to OrderDTO
    @Mapping(target = "products", source = "order.products") // Map MtdOrder products to ProductDTO
    @Mapping(target = "details", source = "order.details")
    OrderDetailDTO toDetailDTO(MtdOrder order);

}
