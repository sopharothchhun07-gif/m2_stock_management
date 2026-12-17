
package kh.edu.istad.myproject.controller;

import kh.edu.istad.myproject.dto.UserCreateRequest;
import kh.edu.istad.myproject.dto.UserUpdateRequest;
import kh.edu.istad.myproject.dto.UserResponse;
import kh.edu.istad.myproject.service.UserService;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // Get all users with pagination
    @GetMapping
    public Page<UserResponse> getAllUsers(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {

        return userService.getAllUserWithPagination(
                pageNumber, pageSize);
    }

    // Get user by ID
    @GetMapping("/{id}")
    public UserResponse getById(@PathVariable UUID id) {
        return userService.getById(id);
    }

    // Create user
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse createUser(
            @RequestBody UserCreateRequest userCreateRequest) {

        return userService.createUser(userCreateRequest);
    }

    // Update user
    @PutMapping("/{id}")
    public UserResponse updateById(
            @PathVariable UUID id,
            @RequestBody UserUpdateRequest userUpdateRequest) {

        return userService.updateById(id, userUpdateRequest);
    }

    // Delete user
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable UUID id) {
        userService.deleteById(id);
    }
}
