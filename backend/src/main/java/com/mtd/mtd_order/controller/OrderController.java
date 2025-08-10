package com.mtd.mtd_order.controller;

import com.mtd.mtd_order.dto.mtdOrder.OrderCreateDTO;
import com.mtd.mtd_order.dto.mtdOrder.OrderDTO;
import com.mtd.mtd_order.dto.mtdOrder.OrderDetailDTO;
import com.mtd.mtd_order.enums.OrderStatus;
import com.mtd.mtd_order.enums.Role;
import com.mtd.mtd_order.mapper.OrderMapper;
import com.mtd.mtd_order.model.MtdOrder;
import com.mtd.mtd_order.model.MtdUser;
import com.mtd.mtd_order.service.OrderService;
import com.mtd.mtd_order.service.UserService;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;


/**
 * REST controller for managing orders.
 */
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;
    private final UserService userService;
    private final OrderMapper orderMapper;


    @Autowired
    public OrderController(OrderService orderService, UserService userService, OrderMapper orderMapper) {
        this.orderService = orderService;
        this.userService = userService;
        this.orderMapper = orderMapper;
    }

    /**
     * Creates a new user.
     *
     * @param createDTO DTO containing user information
     *
     * @return a ResponseEntity containing the created user detail DTO and HTTP status.
     */
    @PostMapping
    public ResponseEntity<OrderDetailDTO> create(
            @RequestBody OrderCreateDTO createDTO) {

        MtdOrder order = orderService.create(orderMapper.toOrder(createDTO));

        return ResponseEntity.ok(orderMapper.toDetailDTO(order));
    }

    /**
     * Retrieves an order by id.
     *
     * @param id id of the order to retrieve
     *
     * @return a ResponseEntity containing the order and HTTP status.
     */
    @GetMapping("/{id}")
    public ResponseEntity<OrderDetailDTO> get(
            @PathVariable(value = "id") Long id) {

        MtdOrder order = orderService.get(id);

        return ResponseEntity.ok(orderMapper.toDetailDTO(order));
    }


    // TODO javadoc
    @GetMapping
    public ResponseEntity<List<OrderDTO>> getOrdersForUserByStatus(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam(name = "status", required = false) String... status) {

        Set<OrderStatus> statusEnums = null;
        if (status != null && status.length > 0 ) {
            statusEnums = Arrays.stream(status)
                    .map(OrderStatus::valueOf)
                    .collect(Collectors.toSet());
        }

        MtdUser user = userService.getByUserUsername(userDetails.getUsername());
        List<MtdOrder> orders;

        if (user.getRole() == Role.ADMIN) {
            orders = orderService.getAllByStatus(statusEnums);
        } else {
            orders = orderService.getAllByCompanyIdAndStatus(user.getCompany().getId(), statusEnums);
        }

        return ResponseEntity.ok(orders.stream().map(orderMapper::toDTO).toList());
    }

    /**
     * Retrieves all orders for a given company.
     *
     * @return a ResponseEntity containing a list of orders and HTTP request.
     */
    /*@GetMapping("/company/{companyId}")
    public ResponseEntity<List<MtdOrder>> getAllByCompanyId(@PathVariable("companyId") Long companyId) {
        List<MtdOrder> orders = orderService.getAllByCompanyId(companyId);
        //return ResponseEntity.ok(orders);
        return new ResponseEntity<>(HttpStatus.MOVED_PERMANENTLY);
    }*/




}
