package com.smarttravel.user.controller;

import com.smarttravel.user.dto.UserResponse;
import com.smarttravel.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
@Tag(name = "User Service", description = "User Management API")
public class UserController {
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get user by ID", description = "Retrieves user information by user ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User found"),
            @ApiResponse(responseCode = "404", description = "User not found")
    })
    public ResponseEntity<UserResponse> getUserById(
            @Parameter(description = "User ID", required = true) @PathVariable Long id) {
        UserResponse user = userService.getUserById(id);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/{id}/exists")
    @Operation(summary = "Check if user exists", description = "Checks if a user exists by user ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User existence checked successfully")
    })
    public ResponseEntity<Map<String, Boolean>> checkUserExists(
            @Parameter(description = "User ID", required = true) @PathVariable Long id) {
        boolean exists = userService.existsById(id);
        return ResponseEntity.ok(Map.of("exists", exists));
    }
}

