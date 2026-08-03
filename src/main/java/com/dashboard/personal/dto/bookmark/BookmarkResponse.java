package com.dashboard.personal.dto.bookmark;

import com.dashboard.personal.entity.Bookmark;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookmarkResponse {
    private Long id;
    private String title;
    private String url;
    private String category;
    private Instant createdAt;

    public static BookmarkResponse from(Bookmark bookmark) {
        return BookmarkResponse.builder()
                .id(bookmark.getId())
                .title(bookmark.getTitle())
                .url(bookmark.getUrl())
                .category(bookmark.getCategory())
                .createdAt(bookmark.getCreatedAt())
                .build();
    }
}