package com.mtd.mtd_order.mapper;

import com.mtd.mtd_order.dto.product.ProductDetailDTO;
import com.mtd.mtd_order.model.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductDetailDTO toDetailDTO(Product product);

}