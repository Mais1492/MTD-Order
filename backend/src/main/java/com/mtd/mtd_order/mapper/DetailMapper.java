package com.mtd.mtd_order.mapper;

import com.mtd.mtd_order.dto.detail.DetailDTO;
import com.mtd.mtd_order.dto.mtdOrder.OrderCreateDTO;
import com.mtd.mtd_order.dto.mtdOrder.OrderDTO;
import com.mtd.mtd_order.dto.mtdOrder.OrderDetailDTO;
import com.mtd.mtd_order.model.Detail;
import com.mtd.mtd_order.model.MtdOrder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DetailMapper {

    DetailDTO toDTO(Detail detail);

    Detail toDetail(DetailDTO DTO);
}