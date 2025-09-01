package com.example.handicraft.model;



import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifying_table")
public class NotifyingTable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "is_read", nullable = false)
    private boolean isRead = false;


    private LocalDateTime createdAt = LocalDateTime.now();
    @ManyToOne

    @JoinColumn(name = "custom_quote_id")
    private CustomQuote customQuote;

private String title;
private String message;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isRead() {
        return isRead;
    }

    public void setRead(boolean read) {
        isRead = read;
    }

    public CustomQuote getCustomQuote() {
        return customQuote;
    }

    public void setCustomQuote(CustomQuote customQuote) {
        this.customQuote = customQuote;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
