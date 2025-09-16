package com.blog.blog.service;

import com.blog.blog.model.Comment;

import java.util.List;
import java.util.Optional;

public interface IserviceComment {
    List<Comment> obtenerComments();
    Optional<Comment> obtenerPorId (Long id);
    void guardarComment (Comment comment);
    void editarComment (Long id , Comment comment);
    void eliminarComment (Long id);
}
