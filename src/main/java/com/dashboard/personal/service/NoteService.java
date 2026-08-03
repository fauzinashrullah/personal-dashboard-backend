package com.dashboard.personal.service;

import com.dashboard.personal.dto.note.NoteRequest;
import com.dashboard.personal.dto.note.NoteResponse;
import com.dashboard.personal.entity.Note;
import com.dashboard.personal.entity.User;
import com.dashboard.personal.exception.ResourceNotFoundException;
import com.dashboard.personal.repository.NoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NoteService {

    private final NoteRepository noteRepository;

    @Transactional(readOnly = true)
    public List<NoteResponse> getNotes(Long userId) {
        return noteRepository.findByOwnerIdOrderByUpdatedAtDescCreatedAtDesc(userId)
                .stream().map(NoteResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public NoteResponse getNote(Long userId, Long noteId) {
        return NoteResponse.from(findOwnedNote(userId, noteId));
    }

    @Transactional
    public NoteResponse createNote(User owner, NoteRequest request) {
        Note note = Note.builder()
                .owner(owner)
                .title(request.getTitle())
                .content(request.getContent())
                .pinned(request.getPinned() != null ? request.getPinned() : false)
                .build();
        return NoteResponse.from(noteRepository.save(note));
    }

    @Transactional
    public NoteResponse updateNote(Long userId, Long noteId, NoteRequest request) {
        Note note = findOwnedNote(userId, noteId);
        note.setTitle(request.getTitle());
        note.setContent(request.getContent());
        if (request.getPinned() != null) note.setPinned(request.getPinned());
        note.setUpdatedAt(Instant.now());
        return NoteResponse.from(noteRepository.save(note));
    }

    @Transactional
    public void deleteNote(Long userId, Long noteId) {
        noteRepository.delete(findOwnedNote(userId, noteId));
    }

    private Note findOwnedNote(Long userId, Long noteId) {
        Note note = noteRepository.findById(noteId)
                .orElseThrow(() -> new ResourceNotFoundException("Note not found: " + noteId));
        if (!note.getOwner().getId().equals(userId)) {
            throw new ResourceNotFoundException("Note not found: " + noteId);
        }
        return note;
    }
}