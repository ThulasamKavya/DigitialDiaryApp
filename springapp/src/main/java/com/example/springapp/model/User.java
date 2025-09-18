package com.example.springapp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users") // avoid SQL reserved keyword 'user'
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    private String password;

    // Getters and Setters
}
