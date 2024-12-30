package com.mtd.mtd_order.mapper;

import com.mtd.mtd_order.dto.mtduser.UserDetailDTO;
import com.mtd.mtd_order.dto.mtduser.UserListDTO;
import com.mtd.mtd_order.dto.mtduser.UserModifyDTO;
import com.mtd.mtd_order.model.MtdUser;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserDetailDTO toDetailDTO(MtdUser user);

    UserListDTO toListDTO(MtdUser user);

    @Mapping(target = "id", source = "id")
    MtdUser toEntity(Long id, UserModifyDTO modifyDTO);

    MtdUser toEntity(UserModifyDTO modifyDTO);
}