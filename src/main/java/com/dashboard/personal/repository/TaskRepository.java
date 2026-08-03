package com.dashboard.personal.repository;

import com.dashboard.personal.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByOwnerIdOrderByCreatedAtDesc(Long ownerId);
    List<Task> findByOwnerIdAndStatus(Long ownerId, Task.TaskStatus status);
    long countByOwnerIdAndStatus(Long ownerId, Task.TaskStatus status);
}