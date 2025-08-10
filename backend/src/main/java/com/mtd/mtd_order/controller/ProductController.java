package com.mtd.mtd_order.controller;

import com.mtd.mtd_order.dto.product.ProductDTO;
import com.mtd.mtd_order.mapper.ProductMapper;
import com.mtd.mtd_order.model.Product;
import com.mtd.mtd_order.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * REST controller for managing products.
 */
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;
    private final ProductMapper productMapper;


    @Autowired
    public ProductController(ProductService productService, ProductMapper productMapper) {
        this.productService = productService;
        this.productMapper = productMapper;
    }



    /**
     * Retrieves all products for a given order.
     *
     * @return a ResponseEntity containing a list of products and HTTP status.
     */
    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<ProductDTO>> getAllByOrderId(@PathVariable("orderId") Long orderId) {
        List<Product> products = productService.getAllByOrderId(orderId);

        return ResponseEntity.ok(products.stream().map(productMapper::toDTO).toList());
    }


}
