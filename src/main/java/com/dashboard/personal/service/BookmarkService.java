package com.dashboard.personal.service;

import com.dashboard.personal.dto.bookmark.BookmarkRequest;
import com.dashboard.personal.dto.bookmark.BookmarkResponse;
import com.dashboard.personal.entity.Bookmark;
import com.dashboard.personal.entity.User;
import com.dashboard.personal.exception.ResourceNotFoundException;
import com.dashboard.personal.repository.BookmarkRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookmarkService {

    private final BookmarkRepository bookmarkRepository;

    @Transactional(readOnly = true)
    public List<BookmarkResponse> getBookmarks(Long userId) {
        return bookmarkRepository.findByOwnerIdOrderByCreatedAtDesc(userId)
                .stream().map(BookmarkResponse::from).toList();
    }

    @Transactional
    public BookmarkResponse createBookmark(User owner, BookmarkRequest request) {
        Bookmark bookmark = Bookmark.builder()
                .owner(owner)
                .title(request.getTitle())
                .url(request.getUrl())
                .category(request.getCategory())
                .build();
        return BookmarkResponse.from(bookmarkRepository.save(bookmark));
    }

    @Transactional
    public BookmarkResponse updateBookmark(Long userId, Long bookmarkId, BookmarkRequest request) {
        Bookmark bookmark = findOwnedBookmark(userId, bookmarkId);
        bookmark.setTitle(request.getTitle());
        bookmark.setUrl(request.getUrl());
        bookmark.setCategory(request.getCategory());
        return BookmarkResponse.from(bookmarkRepository.save(bookmark));
    }

    @Transactional
    public void deleteBookmark(Long userId, Long bookmarkId) {
        bookmarkRepository.delete(findOwnedBookmark(userId, bookmarkId));
    }

    private Bookmark findOwnedBookmark(Long userId, Long bookmarkId) {
        Bookmark bookmark = bookmarkRepository.findById(bookmarkId)
                .orElseThrow(() -> new ResourceNotFoundException("Bookmark not found: " + bookmarkId));
        if (!bookmark.getOwner().getId().equals(userId)) {
            throw new ResourceNotFoundException("Bookmark not found: " + bookmarkId);
        }
        return bookmark;
    }
}