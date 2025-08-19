package com.forumhub.forumhub;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
@Entity
public class Topic {
    @Id
    @GeneratedValue
    private Long id;

    private String title;
    private String description;
    // Getters e Setters (você pode gerar automaticamente na IDE)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}