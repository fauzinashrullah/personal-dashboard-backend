package com.dashboard.personal.dto.dashboard;

import com.dashboard.personal.dto.bookmark.BookmarkResponse;
import com.dashboard.personal.dto.note.NoteResponse;
import com.dashboard.personal.dto.task.TaskResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardSummaryResponse {
    private String displayName;
    private Map<String, Long> taskCounts;
    private List<TaskResponse> recentTasks;
    private List<NoteResponse> pinnedNotes;
    private List<BookmarkResponse> recentBookmarks;
}