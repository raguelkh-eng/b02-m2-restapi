
package kh.edu.istad.restapi.service.impl;

import kh.edu.istad.restapi.dto.UserCreateRequest;
import kh.edu.istad.restapi.dto.UserResponse;
import kh.edu.istad.restapi.dto.UserUpdateRequest;
import kh.edu.istad.restapi.mapper.UseMapper;
import kh.edu.istad.restapi.model.User;
import kh.edu.istad.restapi.repository.UserRepository;
import kh.edu.istad.restapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UseMapper userMapper;

    // Update user by ID
    @Override
    public UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest) {

        User updateUser = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));

        updateUser.setName(userUpdateRequest.name());
        updateUser.setIsActive(userUpdateRequest.isActive());
        updateUser.setUsername(userUpdateRequest.username());

        User updatedUser = userRepository.save(updateUser);

        return userMapper.userToUserResponse(updatedUser);
    }

    // Create user using DTO
    @Override
    public UserResponse create(UserCreateRequest userCreateRequest) {
        // validate username
//        userRepository.findByUsername(userCreateRequest.username())
//                .ifPresent(user -> {
//                    throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exists");
//                });
        if(userRepository.checkUsername(userCreateRequest.username())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exists");
        }
        User savedUser = userMapper.mapUserCreateRequestToUser(userCreateRequest);

        return userMapper.userToUserResponse(savedUser);
    }

    // Create user using Entity
    @Override
    public UserResponse create(User user) {

        user.setId(null);
        user.setIsActive(true);

        User savedUser = userRepository.save(user);

        return userMapper.userToUserResponse(savedUser);
    }

    // Get all users with pagination
    @Override
    public Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize) {

        Pageable pageable = PageRequest.of(pageNumber, pageSize);

        return userRepository.findAll(pageable)
                .map(userMapper::userToUserResponse);
    }

    // Get all users
    @Override
    public List<UserResponse> getAll() {

        return userRepository.findAll()
                .stream()
                .map(userMapper::userToUserResponse)
                .toList();
    }

    // Get user by ID
    @Override
    public UserResponse getById(UUID id) {

        return userRepository.findById(id)
                .map(userMapper::userToUserResponse)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));
    }

    // Delete user by ID
    @Override
    public void deleteById(UUID id) {

        if (!userRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User not found"
            );
        }

        userRepository.deleteById(id);
    }
}
