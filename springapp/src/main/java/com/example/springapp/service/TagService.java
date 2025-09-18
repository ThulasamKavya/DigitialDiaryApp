package com.example.springapp.service;

import com.example.springapp.model.Tag;
import com.example.springapp.repository.TagRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TagService {

    private final TagRepository tagRepository;

    public TagService(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    // Create or Update Tag
    public Tag saveTag(Tag tag) {
        return tagRepository.save(tag);
    }

    // Get all tags
    public List<Tag> getAllTags() {
        return tagRepository.findAll();
    }

    // Find tag by name
    public Tag getTagByName(String name) {
        return tagRepository.findByName(name);
    }

    // JPQL: Count diary entries with a given tag
    public Long countDiaryEntriesByTag(String tagName) {
        return tagRepository.countDiaryEntriesByTagName(tagName);
    }
}
