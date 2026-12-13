package com.mtd.mtd_order.mapper;

import com.mtd.mtd_order.dto.detail.DetailDTO;
import com.mtd.mtd_order.dto.detail.DetailCreateDTO;
import com.mtd.mtd_order.model.Detail;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DetailMapper {

    @Mapping(target = "hasReferenceImage", expression = "java(detail.getReferenceImage() != null && detail.getReferenceImage().length > 0)")
    @Mapping(target = "hasProof", expression = "java(detail.getProof() != null && detail.getProof().length > 0)")
    DetailDTO toDTO(Detail detail);

    Detail toEntity(DetailCreateDTO detail);
}
