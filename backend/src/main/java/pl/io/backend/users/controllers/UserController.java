package pl.io.backend.users.controllers;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.io.backend.users.dto.users.CreateUserRequest;
import pl.io.backend.users.dto.users.UserResponse;
import pl.io.backend.users.mappers.dto.UserMapper;
import pl.io.backend.users.services.UserService;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping("/{id}")
    public UserResponse get(@PathVariable("id")UUID id) {
        return UserMapper.toDTO(userService.findById(id));
    }

    @GetMapping("/")
    List<UserResponse> getAll() {
        return userService.findAll().stream().map(UserMapper::toDTO).toList();
    }

    @PostMapping("/")
    public ResponseEntity<UserResponse> postUser(@RequestBody @Valid CreateUserRequest user) {
        UserResponse userResponse = UserMapper.toDTO(userService.save(user));
        return ResponseEntity.created(URI.create("/rents/" + userResponse.id)).body(userResponse);
    }


}
