
package kh.edu.istad.myproject.service.impl;

import kh.edu.istad.myproject.dto.UserCreateRequest;
import kh.edu.istad.myproject.dto.UserResponse;
import kh.edu.istad.myproject.dto.UserUpdateRequest;
import kh.edu.istad.myproject.mapper.UserMapper;
import kh.edu.istad.myproject.model.User;
import kh.edu.istad.myproject.repository.UserRepository;
import kh.edu.istad.myproject.service.UserService;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private static final String USER_NOT_FOUND = "User not found";

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    // Get all users with pagination
    @Override
    public Page<UserResponse> getAllUserWithPagination(
            int pageNumber, int pageSize) {

        Pageable pageable = PageRequest.of(pageNumber, pageSize);

        return userRepository.findAll(pageable)
                .map(userMapper::mapUserToUserResponse);
    }

    // Get user by ID
    @Override
    public UserResponse getById(UUID id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(USER_NOT_FOUND));

        return userMapper.mapUserToUserResponse(user);
    }

    // Create user
    @Override
    public UserResponse createUser(UserCreateRequest userCreateRequest) {

        // validate username
        if (userRepository.checkUsername(userCreateRequest.username())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Username already exists"
            );
        }

        // validate password

        // transfer or map to entity
        User user = userMapper.mapUserCreateRequestToUser(userCreateRequest);

        user.setIsActive(true);

        // save into database
        User savedUser = userRepository.save(user);

        return userMapper.mapUserToUserResponse(savedUser);
    }

    // Update user
    @Override
    public UserResponse updateById(
            UUID id, UserUpdateRequest userUpdateRequest) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(USER_NOT_FOUND));

        user.setUsername(userUpdateRequest.getName());
        user.setIsActive(userUpdateRequest.getIsActive());

        User updatedUser = userRepository.save(user);

        return userMapper.mapUserToUserResponse(updatedUser);
    }

    // Delete user
    @Override
    public void deleteById(UUID id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(USER_NOT_FOUND));

        userRepository.delete(user);
    }
}
