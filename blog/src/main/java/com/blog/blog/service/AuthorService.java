package com.blog.blog.service;

import com.blog.blog.model.Author;
import com.blog.blog.repository.IAuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class AuthorService implements IserviceAuthor{

    private IAuthorRepository authorRepository;

    @Autowired
    public AuthorService(IAuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    public List<Author> obtenerAutores() {
        return authorRepository.findAll();
    }

    @Override
    public Optional<Author> obtenerPorId(Long id) {
        return authorRepository.findById(id);
    }

    @Override
    public void guardarAuthor(Author author) {
        authorRepository.save(author);
    }

    @Override
    public void editarAuthor(Long id, Author author) {
        Optional<Author> existeAuthor = authorRepository.findById(id);
        if(existeAuthor.isPresent()){
            Author actualizarAuthor = existeAuthor.get();
            actualizarAuthor.setName(author.getName());
            actualizarAuthor.setEmail(author.getEmail());
            authorRepository.save(actualizarAuthor);
        }else {
            throw new RuntimeException("El Author no fue encontrado.");
        }
    }

    @Override
    public void eliminarAuthor(Long id) {
        Optional<Author> existeAuthor = authorRepository.findById(id);
        if(existeAuthor.isPresent()){
            Author eliminarAuthor = existeAuthor.get();
            authorRepository.delete(eliminarAuthor);
        }else {
            throw new RuntimeException("El Author no fue encontrado.");
        }
    }
}
