package com.academic.noticeboard.repository;

import com.academic.noticeboard.model.Notice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NoticeRepository extends JpaRepository<Notice, Long> {

    List<Notice> findAllByOrderByPinnedDescPublishedAtDesc();

    List<Notice> findByPublishedTrueOrderByPinnedDescPublishedAtDesc();

    List<Notice> findByPublishedTrueAndCategoryOrderByPinnedDescPublishedAtDesc(String category);

    List<Notice> findByTitleContainingIgnoreCaseOrContentContainingIgnoreCaseOrderByPinnedDescPublishedAtDesc(
            String title, String content);

    long countByPublishedTrue();
    long countByPinnedTrue();
    long countByCategory(String category);
}
