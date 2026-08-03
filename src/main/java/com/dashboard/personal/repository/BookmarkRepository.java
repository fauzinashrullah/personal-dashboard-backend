package com.dashboard.personal.repository;

import com.dashboard.personal.entity.Bookmark;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookmarkRepository extends JpaRepository<Bookmark, Long> {
    List<Bookmark> findByOwnerIdOrderByCreatedAtDesc(Long ownerId);
}