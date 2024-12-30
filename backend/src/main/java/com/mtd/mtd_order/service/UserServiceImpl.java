package com.mtd.mtd_order.service;

import com.mtd.mtd_order.dto.mtduser.UserDetailDTO;
import com.mtd.mtd_order.dto.mtduser.UserListDTO;
import com.mtd.mtd_order.exception.ResourceNotFoundException;
import com.mtd.mtd_order.model.MtdUser;
import com.mtd.mtd_order.repository.UserRepository;
import com.mtd.mtd_order.util.PageableFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service implementation for managing DocoUser entities.
 */
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public MtdUser create(MtdUser user) {
        return userRepository.save(user);
    }

    @Override
    public MtdUser get(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + id));
    }

    @Override
    public List<MtdUser> getAll() {
        return userRepository.findAll();
    }

    @Override
    public MtdUser update(MtdUser userDetails) {
        if (!userRepository.existsById(userDetails.getId())) {
            throw new ResourceNotFoundException("User not found with id " + userDetails.getId());
        }
        return userRepository.save(userDetails);
    }

    @Override
    public void delete(Long id) {
        try {
            userRepository.deleteById(id);
        } catch (EmptyResultDataAccessException e) {
            throw new ResourceNotFoundException("User not found with id " + id);
        }
    }

    @Override
    public UserDetailDTO getDetailDTO(Long id) {
        return userRepository.findDetailById(id);
    }

    @Override
    public Page<UserListDTO> getAllListDTOs(int page,
                                            int size,
                                            boolean active,
                                            String filter,
                                            String sort) {
        Pageable pageable = PageableFactory.create(page, size, sort);

        return userRepository.findAllUserList(filter, pageable);
    }
}
