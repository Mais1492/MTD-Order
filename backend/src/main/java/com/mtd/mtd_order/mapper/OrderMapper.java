package com.mtd.mtd_order.mapper;

import com.mtd.mtd_order.dto.mtdOrder.OrderDetailDTO;
import com.mtd.mtd_order.model.MtdOrder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(target = "companyName", source = "company.name")
    OrderDetailDTO toDetailDTO(MtdOrder order);

}