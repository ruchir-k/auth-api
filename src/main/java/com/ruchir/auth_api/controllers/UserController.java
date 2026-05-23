package com.ruchir.auth_api.controllers;

import com.ruchir.auth_api.dtos.UserDto;
import com.ruchir.auth_api.entities.User;
import com.ruchir.auth_api.services.UserService;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/v1/users")
@RestController
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/me")
    public ResponseEntity<UserDto> authenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User currentUser = (User) authentication.getPrincipal();
        UserDto userDto =
                new UserDto()
                        .setId(currentUser.getId())
                        .setFullName(currentUser.getFullName())
                        .setEmail(currentUser.getEmail());
        return ResponseEntity.ok(userDto);
    }

    @GetMapping("/")
    public ResponseEntity<List<UserDto>> allUsers() {
        List<User> users = userService.allUsers();
        List<UserDto> userDtos =
                users.stream()
                        .map(
                                user ->
                                        new UserDto()
                                                .setId(user.getId())
                                                .setFullName(user.getFullName())
                                                .setEmail(user.getEmail()))
                        .collect(Collectors.toList());
        return ResponseEntity.ok(userDtos);
    }
}
