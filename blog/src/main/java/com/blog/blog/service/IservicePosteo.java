package com.blog.blog.service;

import com.blog.blog.model.Posteo;

import java.util.List;

public interface IservicePosteo {

    List<Posteo> obtenerPosteos() ;
    Posteo obtenerPorID (long id);
    void guardarPosteo (Posteo posteo);

}
