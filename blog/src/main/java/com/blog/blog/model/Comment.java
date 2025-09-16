package com.blog.blog.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_comment;
    @Column(nullable = false)
    private String text;
    @Column (nullable = false)
    private String createAt;

    @ManyToOne
    @JoinColumn(name = "id_post")
    @JsonBackReference
    private Posteo posteo;

    public Comment() {
    }

    public Comment(Long id_comment, String text, String createAt, Posteo posteo) {
        this.id_comment = id_comment;
        this.text = text;
        this.createAt = createAt;
        this.posteo = posteo;
    }

    public Long getId_comment() {
        return id_comment;
    }

    public void setId_comment(Long id_comment) {
        this.id_comment = id_comment;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getCreateAt() {
        return createAt;
    }

    public void setCreateAt(String createAt) {
        this.createAt = createAt;
    }

    public Posteo getPosteo() {
        return posteo;
    }

    public void setPosteo(Posteo posteo) {
        this.posteo = posteo;
    }
}
