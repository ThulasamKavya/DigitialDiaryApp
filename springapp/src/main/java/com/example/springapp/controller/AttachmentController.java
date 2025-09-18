package com.example.springapp.controller;

import com.example.springapp.model.Attachment;
import com.example.springapp.service.AttachmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attachments")
public class AttachmentController {

    private final AttachmentService attachmentService;

    public AttachmentController(AttachmentService attachmentService) {
        this.attachmentService = attachmentService;
    }

    // Create Attachment
    @PostMapping
    public Attachment createAttachment(@RequestBody Attachment attachment) {
        return attachmentService.saveAttachment(attachment);
    }

    // Get Attachments by DiaryEntry ID
    @GetMapping("/diary/{diaryId}")
    public List<Attachment> getAttachmentsByDiary(@PathVariable Long diaryId) {
        return attachmentService.getAttachmentsByDiaryEntry(diaryId);
    }

    // Get Attachments by FileType
    @GetMapping("/filetype/{fileType}")
    public List<Attachment> getAttachmentsByFileType(@PathVariable String fileType) {
        return attachmentService.getAttachmentsByFileType(fileType);
    }

    // Delete Attachment
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAttachment(@PathVariable Long id) {
        attachmentService.deleteAttachment(id);
        return ResponseEntity.ok("Attachment deleted successfully");
    }
}
