package com.blog.blog.service;

import com.blog.blog.model.Comment;
import com.blog.blog.repository.ICommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CommentService implements IserviceComment{

    private ICommentRepository commentRepository;
    @Autowired
    public CommentService(ICommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }

    @Override
    public List<Comment> obtenerComments() {
        return commentRepository.findAll();
    }

    @Override
    public Optional<Comment> obtenerPorId(Long id) {
        return commentRepository.findById(id);
    }

    @Override
    public void guardarComment(Comment comment) {
        commentRepository.save(comment);
    }

    @Override
    public void editarComment(Long id, Comment comment) {
        Optional <Comment> existComment = commentRepository.findById(id);
        if (existComment.isPresent()){
            Comment actualizarComment = existComment.get();
            actualizarComment.setText(comment.getText());
            actualizarComment.setCreateAt(comment.getCreateAt());
            commentRepository.save(actualizarComment);
        }else {
            throw new RuntimeException("Elcomment no fue encontrado.");
        }
    }

    @Override
    public void eliminarComment(Long id) {
        Optional <Comment> existComment = commentRepository.findById(id);
        if (existComment.isPresent()){
            Comment eliminarComment = existComment.get();
            commentRepository.delete(eliminarComment);
        }else {
            throw new RuntimeException("Elcomment no fue encontrado.");
        }
    }
}
