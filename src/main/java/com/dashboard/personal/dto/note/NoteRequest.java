package com.dashboard.personal.dto.note;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class NoteRequest {

    @NotBlank
    private String title;

    private String content;

    private Boolean pinned;
}