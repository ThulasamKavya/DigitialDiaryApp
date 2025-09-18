package com.example.springapp.service;

import com.example.springapp.model.DiaryEntry;
import com.example.springapp.repository.DiaryEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DiaryEntryService {

    @Autowired
    private DiaryEntryRepository diaryEntryRepository;

    // Save or update diary entry
    public DiaryEntry saveDiaryEntry(DiaryEntry diaryEntry) {
        return diaryEntryRepository.save(diaryEntry);
    }

    // Get entries by userId
    public List<DiaryEntry> getDiaryEntriesByUserId(Long userId) {
        return diaryEntryRepository.findByUserId(userId);
    }

    // Get entries by tag
    public List<DiaryEntry> getDiaryEntriesByTagName(String tagName) {
        return diaryEntryRepository.findByTagName(tagName);
    }

    // Search entries by title
    public List<DiaryEntry> searchDiaryEntriesByTitle(String keyword) {
        return diaryEntryRepository.searchByTitle(keyword);
    }

    // Get entry by id
    public Optional<DiaryEntry> getDiaryEntryById(Long id) {
        return diaryEntryRepository.findById(id);
    }

    // Delete entry by id
    public void deleteDiaryEntryById(Long id) {
        diaryEntryRepository.deleteById(id);
    }
}
