package com.example.springapp.repository;

import com.example.springapp.model.DiaryEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DiaryEntryRepository extends JpaRepository<DiaryEntry, Long> {

    // Get entries by userId
    List<DiaryEntry> findByUserId(Long userId);

    // Get entries by tag name
    @Query("SELECT d FROM DiaryEntry d JOIN d.tags t WHERE t.name = :tagName")
    List<DiaryEntry> findByTagName(@Param("tagName") String tagName);

    // Search by title
    @Query("SELECT d FROM DiaryEntry d WHERE LOWER(d.title) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<DiaryEntry> searchByTitle(@Param("keyword") String keyword);
}
