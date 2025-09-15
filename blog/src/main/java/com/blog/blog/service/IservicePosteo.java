package com.blog.blog.service;

import com.blog.blog.model.Posteo;

import java.util.List;
import java.util.Optional;

public interface IservicePosteo {

    List<Posteo> obtenerPosteos() ;
    Optional<Posteo> obtenerPorID (long id);
    void guardarPosteo (Posteo posteo);

    void editarPosteo(long id, Posteo posteo);

    void eliminarPost(long id);
}
