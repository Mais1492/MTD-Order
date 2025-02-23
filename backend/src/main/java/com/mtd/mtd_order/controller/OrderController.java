package com.mtd.mtd_order.controller;

import com.mtd.mtd_order.model.MtdOrder;
import com.mtd.mtd_order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * REST controller for managing orders.
 */
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService mrOrderService;
    //private final MtdUserMapper mtdUserMapper;

    @Autowired
    public OrderController(OrderService mrOrderService/*, MtdUserMapper mtdUserMapper*/) {
        this.mrOrderService = mrOrderService;
        //this.mtdUserMapper = mtdUserMapper;
    }
    


    /**
     * Creates a new user.
     *
     * @param createDTO DTO containing user information
     *
     * @return a ResponseEntity containing the created user detail DTO and HTTP status.
     */
    @PostMapping
    public ResponseEntity<MtdOrder> create(@RequestBody MtdOrder createDTO) {
        /*MtdUser user = mtdUserMapper.toEntity(createDTO);
        MtdUser savedUser = mtdUserService.create(user);
        MtdUserDetailDTO detailDTO = mtdUserMapper.toDetailDTO(savedUser);
        return new ResponseEntity<>(detailDTO, HttpStatus.CREATED);*/
        return new ResponseEntity<>(HttpStatus.MOVED_PERMANENTLY);
    }

    /**
     * Retrieves an order by id.
     *
     * @param id id of the order to retrieve
     *
     * @return a ResponseEntity containing the order and HTTP status.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MtdOrder> get(@PathVariable Long id) {
        MtdOrder order = mrOrderService.get(id);
        return ResponseEntity.ok(order);
    }

    /**
     * Retrieves all orders.
     *
     * @return a ResponseEntity containing a list of orders and HTTP status.
     */
    @GetMapping
    public ResponseEntity<List<MtdOrder>> getAll() {
        List<MtdOrder> orders = mrOrderService.getAll();
        return ResponseEntity.ok(orders);
    }

    /**
     * Retrieves all orders for a given company.
     *
     * @return a ResponseEntity containing a list of orders and HTTP status.
     */
    @GetMapping("/company/{companyId}")
    public ResponseEntity<List<MtdOrder>> getAllByCompanyId(@PathVariable Long companyId) {
        List<MtdOrder> orders = mrOrderService.getAllByCompanyId(companyId);
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/test")
    public ResponseEntity<String> testConnection() {

        return ResponseEntity.ok("Success");
    }

}
