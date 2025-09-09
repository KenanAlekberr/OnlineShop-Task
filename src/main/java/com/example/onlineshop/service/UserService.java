package com.example.onlineshop.service;

import com.example.onlineshop.dto.request.UserRequest;
import com.example.onlineshop.dto.response.UserResponse;
import com.example.onlineshop.entity.UserEntity;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static lombok.AccessLevel.PRIVATE;

@Service
@FieldDefaults(level = PRIVATE)
public class UserService {
    final Map<Long, UserEntity> users = new HashMap<>();
    Long userIdCounter = 1L;

    public UserResponse createUser(UserRequest userRequest) {
        UserEntity user = new UserEntity(userIdCounter, userRequest.getName(), userRequest.getBalance(), new HashMap<>());

        users.put(userIdCounter, user);
        userIdCounter++;

        return new UserResponse(user.getId(), user.getName(), user.getBalance());
    }

    public UserEntity getUserById(Long id) {
        return users.get(id);
    }

    public UserResponse getUserResponseById(Long id) {
        UserEntity user = users.get(id);

        if (user == null)
            throw new RuntimeException("User not found!");

        return new UserResponse(user.getId(), user.getName(), user.getBalance());
    }

    public List<UserResponse> getAllUsers() {
        List<UserResponse> responses = new ArrayList<>();

        for (UserEntity u : users.values()) {
            responses.add(new UserResponse(u.getId(), u.getName(), u.getBalance()));
        }

        return responses;
    }
}