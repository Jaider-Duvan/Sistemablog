package com.blog.blog.service;

import com.blog.blog.model.Posteo;
import com.blog.blog.repository.IposteoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PosteoService implements IservicePosteo {
    private IposteoRepository postRepository;

    @Autowired
    public  PosteoService (IposteoRepository postRepository){
        this.postRepository = postRepository;
    }

    @Override
    public List<Posteo> obtenerPosteos() {
        return postRepository.findAll();
    }

    @Override
    public Posteo obtenerPorID(long id) {
        return postRepository.findById(id);
    }

    @Override
    public void guardarPosteo(Posteo posteo) {
        postRepository.save(posteo);
    }
}
