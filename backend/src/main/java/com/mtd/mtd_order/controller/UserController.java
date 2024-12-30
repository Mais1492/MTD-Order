package com.mtd.mtd_order.controller;

import com.mtd.mtd_order.dto.mtduser.UserDetailDTO;
import com.mtd.mtd_order.dto.mtduser.UserListDTO;
import com.mtd.mtd_order.dto.mtduser.UserModifyDTO;
import com.mtd.mtd_order.dto.mtduser.PagedResponseDTO;
import com.mtd.mtd_order.mapper.UserMapper;
import com.mtd.mtd_order.model.MtdUser;
import com.mtd.mtd_order.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


/**
 * REST controller for managing users.
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    @Autowired
    public UserController(UserService userService, UserMapper userMapper) {
        this.userService = userService;
        this.userMapper = userMapper;
    }

    /**
     * Creates a new user.
     *
     * @param createDTO DTO containing user information
     *
     * @return a ResponseEntity containing the created user detail DTO and HTTP status.
     */
    @PostMapping
    public ResponseEntity<UserDetailDTO> create(@RequestBody UserModifyDTO createDTO) {
        MtdUser user = userMapper.toEntity(createDTO);
        MtdUser savedUser = userService.create(user);
        UserDetailDTO detailDTO = userMapper.toDetailDTO(savedUser);
        return new ResponseEntity<>(detailDTO, HttpStatus.CREATED);
    }

    /**
     * Retrieves a user by id.
     *
     * @param id id of the user to retrieve
     *
     * @return a ResponseEntity containing the user detail DTO and HTTP status.
     */
    @GetMapping("/{id}")
    public ResponseEntity<UserDetailDTO> get(@PathVariable Long id) {
        UserDetailDTO user = userService.getDetailDTO(id);
        return ResponseEntity.ok(user);
    }

    /**
     * Retrieves all users.
     *
     * @return a ResponseEntity containing a list of user list DTOs and HTTP status.
     */
    @GetMapping
    public ResponseEntity<PagedResponseDTO<UserListDTO>> getAll(
            @RequestParam(name = "pageSize", defaultValue = "50", required = false) int pageSize,
            @RequestParam(name = "page", required = true) int page,
            @RequestParam(defaultValue = "lastName,asc") String sort,
            @RequestParam(required = false) String filter,
            @RequestParam(name = "active", defaultValue = "false", required = false) boolean active) {

        Page<UserListDTO> userPage = userService.getAllListDTOs(page, pageSize, active, filter, sort);

        PagedResponseDTO<UserListDTO> response = new PagedResponseDTO<>(
                userPage.getContent(),
                userPage.getNumber(),
                userPage.getTotalElements(),
                userPage.getTotalPages()
        );

        return ResponseEntity.ok(response);
    }

    /**
     * Updates an existing user.
     *
     * @param id        id of the user to update
     * @param updateDTO DTO containing updated user information
     *
     * @return a ResponseEntity containing the updated user detail DTO and HTTP status.
     */
    @PutMapping("/{id}")
    public ResponseEntity<UserDetailDTO> update(@PathVariable Long id, @RequestBody UserModifyDTO updateDTO) {
        MtdUser userToUpdate = userMapper.toEntity(id, updateDTO);
        MtdUser updatedUser = userService.update(userToUpdate);
        UserDetailDTO detailDTO = userMapper.toDetailDTO(updatedUser);
        return ResponseEntity.ok(detailDTO);
    }

    /**
     * Deletes a user by id.
     *
     * @param id id of the user to delete
     *
     * @return a ResponseEntity with no content and HTTP status.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
