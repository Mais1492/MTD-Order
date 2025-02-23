package com.mtd.mtd_order.controller;

import com.mtd.mtd_order.dto.mtdOrder.OrderDetailDTO;
import com.mtd.mtd_order.enums.OrderStatus;
import com.mtd.mtd_order.enums.Role;
import com.mtd.mtd_order.mapper.OrderMapper;
import com.mtd.mtd_order.model.MtdOrder;
import com.mtd.mtd_order.model.MtdUser;
import com.mtd.mtd_order.service.OrderService;
import com.mtd.mtd_order.service.UserService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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
    /*@PostMapping
    public ResponseEntity<MtdOrder> create(@RequestBody MtdOrder createDTO) {
        MtdUser user = mtdUserMapper.toEntity(createDTO);
        MtdUser savedUser = mtdUserService.create(user);
        MtdUserDetailDTO detailDTO = mtdUserMapper.toDetailDTO(savedUser);
        return new ResponseEntity<>(detailDTO, HttpStatus.CREATED);
        return new ResponseEntity<>(HttpStatus.MOVED_PERMANENTLY);
    }*/

    /**
     * Retrieves an order by id.
     *
     * @param id id of the order to retrieve
     *
     * @return a ResponseEntity containing the order and HTTP status.
     */
    @GetMapping("/{id}")
    public ResponseEntity<MtdOrder> get(@PathVariable Long id) {
        MtdOrder order = orderService.get(id);
        return ResponseEntity.ok(order);
    }

    /**
     * Retrieves all orders.
     *
     * @return a ResponseEntity containing a list of orders and HTTP status.
     */
    /*@GetMapping
    public ResponseEntity<List<MtdOrder>> getAll() {
        List<MtdOrder> orders = mrOrderService.getAll();
        return ResponseEntity.ok(orders);
    }

     */

    /**
     * Retrieves all orders for a given company.
     *
     * @return a ResponseEntity containing a list of orders and HTTP status.
     */
    /*@GetMapping("/company/{companyId}")
    public ResponseEntity<List<MtdOrder>> getAllByCompanyId(@PathVariable("companyId") Long companyId) {
        List<MtdOrder> orders = orderService.getAllByCompanyId(companyId);
        //return ResponseEntity.ok(orders);
        return new ResponseEntity<>(HttpStatus.MOVED_PERMANENTLY);
    }*/

    @PostMapping
    public ResponseEntity<List<OrderDetailDTO>> getOrdersForUserByStatus(@RequestBody String status,
                                                                         @AuthenticationPrincipal UserDetails userDetails) {
        OrderStatus statusEnum = null;
        // TODO extract status
        /*if (status != null) {
            statusEnum = OrderStatus.valueOf(status);
        }*/

        MtdUser user = userService.getByUserUsername(userDetails.getUsername());
        List<MtdOrder> orders;

        if (user.getRole() == Role.ADMIN) {
            orders = orderService.getAllByStatus(statusEnum);

        } else {
            orders = orderService.getAllByCompanyIdAndStatus(user.getCompany().getId(), statusEnum);
        }

        return ResponseEntity.ok(orders.stream().map(orderMapper::toDetailDTO).toList());
    }

}
