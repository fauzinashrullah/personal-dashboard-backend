package com.dashboard.personal.service;

import com.dashboard.personal.dto.task.TaskRequest;
import com.dashboard.personal.dto.task.TaskResponse;
import com.dashboard.personal.entity.Task;
import com.dashboard.personal.entity.User;
import com.dashboard.personal.exception.ResourceNotFoundException;
import com.dashboard.personal.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    @Transactional(readOnly = true)
    public List<TaskResponse> getTasks(Long userId) {
        return taskRepository.findByOwnerIdOrderByCreatedAtDesc(userId)
                .stream().map(TaskResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public TaskResponse getTask(Long userId, Long taskId) {
        return TaskResponse.from(findOwnedTask(userId, taskId));
    }

    @Transactional
    public TaskResponse createTask(Long userId, User owner, TaskRequest request) {
        Task task = Task.builder()
                .owner(owner)
                .title(request.getTitle())
                .description(request.getDescription())
                .status(request.getStatus() != null ? request.getStatus() : Task.TaskStatus.TODO)
                .priority(request.getPriority() != null ? request.getPriority() : Task.Priority.MEDIUM)
                .dueDate(request.getDueDate())
                .build();
        return TaskResponse.from(taskRepository.save(task));
    }

    @Transactional
    public TaskResponse updateTask(Long userId, Long taskId, TaskRequest request) {
        Task task = findOwnedTask(userId, taskId);
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        if (request.getStatus() != null) task.setStatus(request.getStatus());
        if (request.getPriority() != null) task.setPriority(request.getPriority());
        task.setDueDate(request.getDueDate());
        task.setUpdatedAt(Instant.now());
        return TaskResponse.from(taskRepository.save(task));
    }

    @Transactional
    public void deleteTask(Long userId, Long taskId) {
        Task task = findOwnedTask(userId, taskId);
        taskRepository.delete(task);
    }

    private Task findOwnedTask(Long userId, Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found: " + taskId));
        if (!task.getOwner().getId().equals(userId)) {
            throw new ResourceNotFoundException("Task not found: " + taskId);
        }
        return task;
    }
}