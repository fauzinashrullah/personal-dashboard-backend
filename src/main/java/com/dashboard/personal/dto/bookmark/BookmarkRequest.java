package com.dashboard.personal.dto.bookmark;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BookmarkRequest {

    @NotBlank
    private String title;

    @NotBlank
    private String url;

    private String category;
}