package com.example.springapp.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tags")
public class Tag {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // Many-to-Many with DiaryEntry
    @ManyToMany(mappedBy = "tags")
    private Set<DiaryEntry> diaryEntries = new HashSet<>();

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Set<DiaryEntry> getDiaryEntries() { return diaryEntries; }
    public void setDiaryEntries(Set<DiaryEntry> diaryEntries) { this.diaryEntries = diaryEntries; }

    @Override
    public String toString() {
        return "Tag{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
