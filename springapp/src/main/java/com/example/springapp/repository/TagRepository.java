package com.example.springapp.repository;

import com.example.springapp.model.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface TagRepository extends JpaRepository<Tag, Long> {

    Tag findByName(String name);

    // JPQL: count diary entries linked to a tag
    @Query("SELECT COUNT(de) FROM DiaryEntry de JOIN de.tags t WHERE t.name = :tagName")
    Long countDiaryEntriesByTagName(String tagName);
}
