package com.post_hub.iam_service.model.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "posts")
@Getter
@Setter

public class Post {

    public static final String ID_FIELD = "id";
    public static final String TITLE_NAME_FIELD = "title";
    public static final String CONTENT_NAME_FIELD = "content";
    public static final String LIKES_NAME_FIELD = "likes";
    public static final String DELETED_FIELD = "deleted";
    // статические поля для обращения к названиям колонок

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // нужно чтобы значение для поля генерировалось автоматически
    private Integer id;

    @Column(nullable = false) // обязательно для заполнения
    private String title;

    @Column(nullable = false, length = 500)
    private String content;

    @Column(nullable = false, updatable = false) // нельзя изменять
    private LocalDateTime created = LocalDateTime.now();

    @Column(nullable = false)
    private LocalDateTime updated = LocalDateTime.now();

    @Column(nullable = false, columnDefinition = "integer default 0")
    private Integer likes = 0;

    @Column(nullable = false)
    private Boolean deleted = false;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "created_by") // чтобы точно соответствовало имени в базе
    private String createdBy;
}
