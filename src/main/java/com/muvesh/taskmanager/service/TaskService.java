package com.muvesh.taskmanager.service;


import com.muvesh.taskmanager.dto.CreateTaskDto;
import com.muvesh.taskmanager.dto.TaskDto;
import com.muvesh.taskmanager.dto.UpdateTaskDto;
import com.muvesh.taskmanager.entity.Task;
import com.muvesh.taskmanager.exception.ResourceNotFoundException;
import com.muvesh.taskmanager.repository.TaskRepository;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;
import java.util.stream.Collectors;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository){

        this.taskRepository = taskRepository;
    }

    public TaskDto createTask(CreateTaskDto createTaskDto) {

            Task task = new Task();

            task.setTitle(createTaskDto.getTitle());
            task.setDescription(createTaskDto.getDescription());
            task.setStatus(createTaskDto.getStatus());

            Task savedTask = taskRepository.save(task);

            TaskDto taskDto = new TaskDto();

            taskDto.setId(savedTask.getId());
            taskDto.setTitle(savedTask.getTitle());
            taskDto.setDescription(savedTask.getDescription());
            taskDto.setStatus(savedTask.getStatus());

            return taskDto;

    }
    public Page<TaskDto> getAllTasks(Pageable pageable) {
        return taskRepository.findAll(pageable)
                .map(task ->{

                    TaskDto taskDto = new TaskDto();

                    taskDto.setDescription(task.getDescription());
                    taskDto.setId(task.getId());
                    taskDto.setTitle(task.getTitle());
                    taskDto.setStatus(task.getStatus());

                    return taskDto;
                });
    }

    public TaskDto getTaskById(Long id){

        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task not found with id: "+id
                        )
                );
        TaskDto taskDto = new TaskDto();

        taskDto.setId(task.getId());
        taskDto.setStatus(task.getStatus());
        taskDto.setTitle(task.getTitle());
        taskDto.setDescription(task.getDescription());

        return taskDto;
    }

    public void deleteTask(Long id){
        taskRepository.deleteById(id);
    }

    public Optional<TaskDto> updateTask(Long id, UpdateTaskDto updateTaskDto) {

        return taskRepository.findById(id)
                .map(existingTask -> {

                    existingTask.setTitle(updateTaskDto.getTitle());
                    existingTask.setDescription(updateTaskDto.getDescription());
                    existingTask.setStatus(updateTaskDto.getStatus());

                    Task savedTask = taskRepository.save(existingTask);

                    TaskDto taskDto = new TaskDto();

                    taskDto.setId(savedTask.getId());
                    taskDto.setTitle(savedTask.getTitle());
                    taskDto.setDescription(savedTask.getDescription());
                    taskDto.setStatus(savedTask.getStatus());

                    return taskDto;
                });
    }

    public Optional<TaskDto> patchTask(Long id, UpdateTaskDto updateTaskDto) {

        return taskRepository.findById(id)
                .map(existingTask -> {

                    if(updateTaskDto.getTitle() != null){
                        existingTask.setTitle(updateTaskDto.getTitle());
                    }

                    if(updateTaskDto.getDescription() != null) {
                        existingTask.setDescription(updateTaskDto.getDescription());
                    }

                    if(updateTaskDto.getStatus() != null){
                        existingTask.setStatus(updateTaskDto.getStatus());
                    }

                    Task savedtask = taskRepository.save(existingTask);

                    TaskDto taskDto = new TaskDto();

                    taskDto.setId(savedtask.getId());
                    taskDto.setDescription(savedtask.getDescription());
                    taskDto.setTitle(savedtask.getTitle());
                    taskDto.setStatus(savedtask.getStatus());

                    return  taskDto;
                });

    }


}
