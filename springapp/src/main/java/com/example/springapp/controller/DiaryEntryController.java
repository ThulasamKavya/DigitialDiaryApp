package com.example.springapp.controller;

import com.example.springapp.model.DiaryEntry;
import com.example.springapp.service.DiaryEntryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/diary")
public class DiaryEntryController {

    private final DiaryEntryService diaryEntryService;

    public DiaryEntryController(DiaryEntryService diaryEntryService) {
        this.diaryEntryService = diaryEntryService;
    }

    // Create or Update
    @PostMapping
    public DiaryEntry createDiary(@RequestBody DiaryEntry diaryEntry) {
        return diaryEntryService.saveDiaryEntry(diaryEntry);
    }

    // Get by User
    @GetMapping("/user/{userId}")
    public List<DiaryEntry> getDiaryByUser(@PathVariable Long userId) {
        return diaryEntryService.getDiaryEntriesByUserId(userId);
    }

    // Get by Tag
    @GetMapping("/tag/{tagName}")
    public List<DiaryEntry> getDiaryByTag(@PathVariable String tagName) {
        return diaryEntryService.getDiaryEntriesByTagName(tagName);
    }

    // Search by Title
    @GetMapping("/search/{keyword}")
    public List<DiaryEntry> searchDiary(@PathVariable String keyword) {
        return diaryEntryService.searchDiaryEntriesByTitle(keyword);
    }

    // Get by ID
    @GetMapping("/{id}")
    public ResponseEntity<DiaryEntry> getDiaryById(@PathVariable Long id) {
        return diaryEntryService.getDiaryEntryById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDiary(@PathVariable Long id) {
        diaryEntryService.deleteDiaryEntryById(id);
        return ResponseEntity.ok("Diary entry deleted successfully");
    }
}
