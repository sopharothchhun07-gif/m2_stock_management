
package kh.edu.istad.myproject.service;

import kh.edu.istad.myproject.dto.UserCreateRequest;
import kh.edu.istad.myproject.dto.UserUpdateRequest;
import kh.edu.istad.myproject.dto.UserResponse;

import org.springframework.data.domain.Page;
import java.util.UUID;

public interface UserService {

    Page<UserResponse> getAllUserWithPagination(
            int pageNumber, int pageSize);

    UserResponse getById(UUID id);

    UserResponse createUser(UserCreateRequest userCreateRequest);

    UserResponse updateById(
            UUID id, UserUpdateRequest userUpdateRequest);

    void deleteById(UUID id);
}
