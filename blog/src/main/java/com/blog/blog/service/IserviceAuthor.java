package com.blog.blog.service;

import com.blog.blog.model.Author;

import java.util.List;
import java.util.Optional;

public interface IserviceAuthor {

    List <Author> obtenerAutores();
    Optional<Author> obtenerPorId (Long id);
    void guardarAuthor (Author author);
    void editarAuthor (Long id , Author author);
    void eliminarAuthor (Long id);

}
