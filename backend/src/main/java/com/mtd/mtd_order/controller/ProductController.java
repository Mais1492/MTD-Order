package com.mtd.mtd_order.controller;

import com.mtd.mtd_order.dto.mtdOrder.OrderDetailDTO;
import com.mtd.mtd_order.dto.product.ProductDetailDTO;
import com.mtd.mtd_order.enums.Role;
import com.mtd.mtd_order.mapper.OrderMapper;
import com.mtd.mtd_order.mapper.ProductMapper;
import com.mtd.mtd_order.model.MtdOrder;
import com.mtd.mtd_order.model.MtdUser;
import com.mtd.mtd_order.model.Product;
import com.mtd.mtd_order.service.OrderService;
import com.mtd.mtd_order.service.ProductService;
import com.mtd.mtd_order.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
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
    public ResponseEntity<List<ProductDetailDTO>> getAllByOrderId(@PathVariable("orderId") Long orderId) {
        List<Product> products = productService.getAllByOrderId(orderId);

        return ResponseEntity.ok(products.stream().map(productMapper::toDetailDTO).toList());
    }


}
