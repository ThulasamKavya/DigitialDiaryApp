package com.example.springapp.service;

import com.example.springapp.model.Attachment;
import com.example.springapp.repository.AttachmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttachmentService {

    private final AttachmentRepository attachmentRepository;

    public AttachmentService(AttachmentRepository attachmentRepository) {
        this.attachmentRepository = attachmentRepository;
    }

    // Save or update attachment
    public Attachment saveAttachment(Attachment attachment) {
        if (attachment == null) throw new IllegalArgumentException("Attachment cannot be null");
        return attachmentRepository.save(attachment);
    }

    // Get attachments by DiaryEntry ID
    public List<Attachment> getAttachmentsByDiaryEntry(Long diaryId) {
        return attachmentRepository.findByDiaryEntryId(diaryId);
    }

    // Get attachments by file type
    public List<Attachment> getAttachmentsByFileType(String fileType) {
        return attachmentRepository.findByFileType(fileType);
    }

    // Delete attachment
    public void deleteAttachment(Long id) {
        if (!attachmentRepository.existsById(id))
            throw new IllegalArgumentException("Attachment with ID " + id + " does not exist");
        attachmentRepository.deleteById(id);
    }
}
