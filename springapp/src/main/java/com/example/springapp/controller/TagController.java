package com.example.springapp.controller;

import com.example.springapp.model.Tag;
import com.example.springapp.service.TagService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tags")
public class TagController {

    private final TagService tagService;

    public TagController(TagService tagService) {
        this.tagService = tagService;
    }

    // ✅ Create Tag
    @PostMapping
    public Tag createTag(@RequestBody Tag tag) {
        return tagService.saveTag(tag);
    }

    // ✅ Get All Tags
    @GetMapping
    public List<Tag> getAllTags() {
        return tagService.getAllTags();
    }

    // ✅ Get Tag by Name
    @GetMapping("/{name}")
    public Tag getTagByName(@PathVariable String name) {
        return tagService.getTagByName(name);
    }

    // ✅ JPQL: Count diary entries by Tag
    @GetMapping("/count/{tagName}")
    public Long countDiaryByTag(@PathVariable String tagName) {
        return tagService.countDiaryEntriesByTag(tagName);
    }
}
