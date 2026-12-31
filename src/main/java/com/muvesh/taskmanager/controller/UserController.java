package com.muvesh.taskmanager.controller;


import com.muvesh.taskmanager.dto.CreateUserDto;
import com.muvesh.taskmanager.dto.LoginRequestDto;
import com.muvesh.taskmanager.dto.TaskDto;
import com.muvesh.taskmanager.dto.UserDto;
import com.muvesh.taskmanager.entity.User;
import com.muvesh.taskmanager.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.muvesh.taskmanager.service.TaskService;
import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;
    private final TaskService taskService;


    public UserController(UserService userService, TaskService taskService){
        this.userService = userService;
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<UserDto> createUser(@RequestBody CreateUserDto createUserDto) {
        return ResponseEntity.ok(userService.createUser(createUserDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id) {
        return userService.getUserById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/tasks")
    public ResponseEntity<List<TaskDto>> getTaskByUserId(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.getTaskByUserId(id));
    }

    @PostMapping("/login")
    public ResponseEntity<UserDto> login(
            @RequestBody LoginRequestDto loginRequestDto) {
        UserDto userDto = userService.login(loginRequestDto);
        return ResponseEntity.ok(userDto);
    }
}
