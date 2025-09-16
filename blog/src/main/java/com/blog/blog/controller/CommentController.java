package com.blog.blog.controller;

import com.blog.blog.model.Author;
import com.blog.blog.model.Comment;
import com.blog.blog.service.CommentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/comment")
public class CommentController {

    private CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping
    public Object listaComments (){
        return  commentService.obtenerComments();
    }

    @GetMapping("/{id}")
    public Object ListaCommentsID (@PathVariable Long id){
        return  commentService.obtenerPorId(id);
    }

    @PostMapping("/crear")
    public ResponseEntity<String> guardarAuthor (@RequestBody Comment comment){
        commentService.guardarComment(comment);
        return ResponseEntity.ok("Comment Guardado con exito []~(￣▽￣)~*");
    }

    @PutMapping ("/editar/{id}")
    public ResponseEntity <String> editarComment (@PathVariable Long id, @RequestBody Comment comment){
        commentService.editarComment(id,comment);
        return ResponseEntity.ok("Comment editado con exito []~(￣▽￣)~*");
    }

    @DeleteMapping ("/eliminar/{id}")
    public ResponseEntity <String> eliminarComment (@PathVariable Long id ){
        commentService.eliminarComment(id);
        return ResponseEntity.ok("Comment eliminado con exito ");
    }
}
