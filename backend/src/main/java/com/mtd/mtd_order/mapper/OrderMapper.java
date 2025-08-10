package com.mtd.mtd_order.mapper;

import com.mtd.mtd_order.dto.mtdOrder.OrderCreateDTO;
import com.mtd.mtd_order.dto.mtdOrder.OrderDTO;
import com.mtd.mtd_order.dto.mtdOrder.OrderDetailDTO;
import com.mtd.mtd_order.model.MtdOrder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    // TODO change to company.user.name
    @Mapping(target = "companyName", source = "company.name")
    @Mapping(target = "strictDeliveryDate", source = "strictDeliveryDate")
    OrderDTO toDTO(MtdOrder order);

    @Mapping(target = "order", source = "order") // Map MtdOrder to OrderDTO
    @Mapping(target = "products", source = "order.products") // Map MtdOrder products to ProductDTO
    @Mapping(target = "details", source = "order.details")
    OrderDetailDTO toDetailDTO(MtdOrder order);

    MtdOrder toOrder(OrderCreateDTO createDTO);
}