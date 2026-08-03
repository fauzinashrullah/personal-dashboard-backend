package com.dashboard.personal.controller;

import com.dashboard.personal.dto.task.TaskRequest;
import com.dashboard.personal.dto.task.TaskResponse;
import com.dashboard.personal.security.UserPrincipal;
import com.dashboard.personal.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @GetMapping
    public ResponseEntity<List<TaskResponse>> getTasks(@AuthenticationPrincipal UserPrincipal principal) {
        return ResponseEntity.ok(taskService.getTasks(principal.getId()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTask(@AuthenticationPrincipal UserPrincipal principal,
                                                 @PathVariable Long id) {
        return ResponseEntity.ok(taskService.getTask(principal.getId(), id));
    }

    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@AuthenticationPrincipal UserPrincipal principal,
                                                    @Valid @RequestBody TaskRequest request) {
        TaskResponse response = taskService.createTask(principal.getId(), principal.getUser(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(@AuthenticationPrincipal UserPrincipal principal,
                                                    @PathVariable Long id,
                                                    @Valid @RequestBody TaskRequest request) {
        return ResponseEntity.ok(taskService.updateTask(principal.getId(), id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@AuthenticationPrincipal UserPrincipal principal,
                                            @PathVariable Long id) {
        taskService.deleteTask(principal.getId(), id);
        return ResponseEntity.noContent().build();
    }
}