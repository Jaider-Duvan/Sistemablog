package com.blog.blog.repository;

import com.blog.blog.model.Posteo;

import java.util.List;

public interface IposteoRepository {

    List <Posteo> findAll();
    Posteo findById(long id);
    void save (Posteo posteo);
}
