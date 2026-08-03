package com.dashboard.personal.repository;

import com.dashboard.personal.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findByOwnerIdOrderByUpdatedAtDescCreatedAtDesc(Long ownerId);
}