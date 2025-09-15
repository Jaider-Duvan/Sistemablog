package com.blog.blog.service;

import com.blog.blog.model.Posteo;
import com.blog.blog.repository.IposteoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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
    public Optional<Posteo> obtenerPorID(long id) {
        return postRepository.findById(id);
    }

    @Override
    public void guardarPosteo(Posteo posteo) {
        postRepository.save(posteo);
    }

    @Override
    public void editarPosteo(long id, Posteo posteo){
        Optional<Posteo> existePost = postRepository.findById(id);
        if(existePost.isPresent()){
            Posteo actualizarPost = existePost.get();
            actualizarPost.setTitulo(posteo.getTitulo());
            actualizarPost.setAutor(posteo.getAutor());
            postRepository.save(actualizarPost);
        }else {
            throw new RuntimeException("El post no fue encontrado.");
        }
    }

    @Override
    public void eliminarPost(long id){
        Optional<Posteo> existePost = postRepository.findById(id);
        if(existePost.isPresent()){
            Posteo eliminarPost = existePost.get();
            postRepository.delete(eliminarPost);

        }else {
            throw new RuntimeException("El post no fue encontrado.");
        }
    }

}
