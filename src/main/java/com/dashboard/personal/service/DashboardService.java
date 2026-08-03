package com.dashboard.personal.service;

import com.dashboard.personal.dto.bookmark.BookmarkResponse;
import com.dashboard.personal.dto.dashboard.DashboardSummaryResponse;
import com.dashboard.personal.dto.note.NoteResponse;
import com.dashboard.personal.dto.task.TaskResponse;
import com.dashboard.personal.entity.Task;
import com.dashboard.personal.entity.User;
import com.dashboard.personal.repository.BookmarkRepository;
import com.dashboard.personal.repository.NoteRepository;
import com.dashboard.personal.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final TaskRepository taskRepository;
    private final NoteRepository noteRepository;
    private final BookmarkRepository bookmarkRepository;

    @Transactional(readOnly = true)
    public DashboardSummaryResponse getSummary(User user) {
        Long userId = user.getId();

        Map<String, Long> taskCounts = new LinkedHashMap<>();
        for (Task.TaskStatus status : Task.TaskStatus.values()) {
            taskCounts.put(status.name(), taskRepository.countByOwnerIdAndStatus(userId, status));
        }

        List<TaskResponse> recentTasks = taskRepository.findByOwnerIdOrderByCreatedAtDesc(userId)
                .stream().limit(5).map(TaskResponse::from).toList();

        List<NoteResponse> pinnedNotes = noteRepository.findByOwnerIdOrderByUpdatedAtDescCreatedAtDesc(userId)
                .stream().filter(n -> Boolean.TRUE.equals(n.getPinned())).map(NoteResponse::from).toList();

        List<BookmarkResponse> recentBookmarks = bookmarkRepository.findByOwnerIdOrderByCreatedAtDesc(userId)
                .stream().limit(5).map(BookmarkResponse::from).toList();

        return DashboardSummaryResponse.builder()
                .displayName(user.getDisplayName())
                .taskCounts(taskCounts)
                .recentTasks(recentTasks)
                .pinnedNotes(pinnedNotes)
                .recentBookmarks(recentBookmarks)
                .build();
    }
}