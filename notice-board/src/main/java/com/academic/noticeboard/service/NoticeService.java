package com.academic.noticeboard.service;

import com.academic.noticeboard.model.Notice;
import com.academic.noticeboard.repository.NoticeRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NoticeService {

    private final NoticeRepository noticeRepository;

    public NoticeService(NoticeRepository noticeRepository) {
        this.noticeRepository = noticeRepository;
    }

    public List<Notice> getActiveNotices() {
        LocalDateTime now = LocalDateTime.now();
        return noticeRepository.findByPublishedTrueOrderByPinnedDescPublishedAtDesc()
                .stream()
                .filter(n -> n.getExpiresAt() == null || n.getExpiresAt().isAfter(now))
                .toList();
    }

    public List<Notice> getAll() {
        return noticeRepository.findAllByOrderByPinnedDescPublishedAtDesc();
    }

    public List<Notice> search(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return getActiveNotices();
        }
        return noticeRepository
                .findByTitleContainingIgnoreCaseOrContentContainingIgnoreCaseOrderByPinnedDescPublishedAtDesc(
                        keyword, keyword)
                .stream()
                .filter(Notice::isPublished)
                .toList();
    }

    public List<Notice> byCategory(String category) {
        if (category == null || category.isBlank()) {
            return getActiveNotices();
        }
        return noticeRepository
                .findByPublishedTrueAndCategoryOrderByPinnedDescPublishedAtDesc(category);
    }

    public Notice findById(Long id) {
        return noticeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Notice not found."));
    }

    public Notice save(Notice notice) {
        if (notice.getPublishedAt() == null) {
            notice.setPublishedAt(LocalDateTime.now());
        }
        return noticeRepository.save(notice);
    }

    public void delete(Long id) {
        noticeRepository.deleteById(id);
    }

    public long total() {
        return noticeRepository.count();
    }

    public long published() {
        return noticeRepository.countByPublishedTrue();
    }

    public long pinned() {
        return noticeRepository.countByPinnedTrue();
    }

    public long academic() {
        return noticeRepository.countByCategory("Academic");
    }
}
