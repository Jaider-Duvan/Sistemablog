package com.blog.blog.controller;

import com.blog.blog.model.Author;
import com.blog.blog.model.Posteo;
import com.blog.blog.service.AuthorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/author")
public class AuthorController {

    private AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @GetMapping
    public List<Author> listaAuthor (){
        return  authorService.obtenerAutores();
    }

    @GetMapping("/{id}")
    public Object ListauthoresID (@PathVariable Long id){
        return  authorService.obtenerPorId(id);
    }

    @PostMapping("/crear")
    public ResponseEntity<String> guardarAuthor (@RequestBody Author author){
        authorService.guardarAuthor(author);
        return ResponseEntity.ok("Author Guardado con exito []~(￣▽￣)~*");
    }

    @PutMapping ("/editar/{id}")
    public ResponseEntity <String> editarAuthor (@PathVariable Long id, @RequestBody Author author){
        authorService.editarAuthor(id,author);
        return ResponseEntity.ok("Author editado con exito []~(￣▽￣)~*");
    }

    @DeleteMapping ("/eliminar/{id}")
    public ResponseEntity <String> eliminarAuthor (@PathVariable Long id ){
        authorService.eliminarAuthor(id);
        return ResponseEntity.ok("Author eliminado con exito ");
    }

}
