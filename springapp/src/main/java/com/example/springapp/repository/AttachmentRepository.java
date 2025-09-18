package com.example.springapp.repository;

import com.example.springapp.model.Attachment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AttachmentRepository extends JpaRepository<Attachment, Long> {

    // Find attachments by DiaryEntry ID
    @Query("SELECT a FROM Attachment a WHERE a.diaryEntry.id = :diaryId")
    List<Attachment> findByDiaryEntryId(@Param("diaryId") Long diaryId);

    // Find attachments by file type
    List<Attachment> findByFileType(String fileType);
}
