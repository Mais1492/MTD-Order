package com.mtd.mtd_order.mapper;

import com.mtd.mtd_order.dto.mtduser.UserDetailDTO;
import com.mtd.mtd_order.model.MtdUser;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserDetailDTO toDetailDTO(MtdUser user);

}