package com.example.springapp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String message;

    private boolean readStatus = false;  // ✅ field

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // ✅ Getter
    public boolean isReadStatus() {
        return readStatus;
    }

    // ✅ Setter
    public void setReadStatus(boolean readStatus) {
        this.readStatus = readStatus;
    }

    // other getters/setters...
}
