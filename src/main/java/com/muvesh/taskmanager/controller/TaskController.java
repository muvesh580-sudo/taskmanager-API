package com.muvesh.taskmanager.controller;


import com.muvesh.taskmanager.dto.CreateTaskDto;
import com.muvesh.taskmanager.dto.TaskDto;
import com.muvesh.taskmanager.dto.UpdateTaskDto;
import com.muvesh.taskmanager.exception.ResourceNotFoundException;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.muvesh.taskmanager.service.TaskService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.data.domain.Pageable;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {

        this.taskService = taskService;
    }


    @GetMapping("/hello")
    public String hello() {

        return "Hello Spring Boot! My Task Manager API is running";
    }

        @GetMapping("/welcome")
        public String welcome() {

        return "Welcome to my task Manager API!";
        }

        @PostMapping("/tasks")
        public ResponseEntity<TaskDto> createTask(
              @Valid @RequestBody CreateTaskDto createTaskDto) {

            TaskDto savedTask = taskService.createTask(createTaskDto);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(savedTask);
        }

        @GetMapping("/tasks")
        public ResponseEntity<Page<TaskDto>> getAllTasks(Pageable pageable) {

            return ResponseEntity.ok(taskService.getAllTasks(pageable));
        }

        @GetMapping("/tasks/{id}")
        public ResponseEntity<TaskDto> getTaskById(@PathVariable Long id) {

            return ResponseEntity.ok(taskService.getTaskById(id));
        }

        @DeleteMapping("/tasks/{id}")
        public ResponseEntity<Void> deleteTask(@PathVariable Long id){

            taskService.deleteTask(id);

            return ResponseEntity.noContent().build();
        }

        @PutMapping("/tasks/{id}")
        public ResponseEntity<TaskDto> updateTask(
                @PathVariable Long id,
                @RequestBody UpdateTaskDto updateTaskDto) {

            return taskService.updateTask(id, updateTaskDto)
                    .map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.<TaskDto>notFound().build());

        }

        @PatchMapping("/tasks/{id}")
        public ResponseEntity<TaskDto> patchTask(
                @PathVariable Long id,
                @RequestBody UpdateTaskDto updateTaskDto) {

            TaskDto updatedTask = taskService.patchTask(id, updateTaskDto)
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Task not found with id: " + id
                    ));

        return ResponseEntity.ok(updatedTask
        );

        }
}
