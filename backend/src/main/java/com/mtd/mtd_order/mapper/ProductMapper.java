package com.mtd.mtd_order.mapper;

import com.mtd.mtd_order.dto.product.ProductDTO;
import com.mtd.mtd_order.dto.product.ProductCreateDTO;
import com.mtd.mtd_order.model.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductDTO toDTO(Product product);

    Product toEntity(ProductCreateDTO product);

}
