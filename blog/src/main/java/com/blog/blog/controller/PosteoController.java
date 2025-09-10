package com.blog.blog.controller;

import com.blog.blog.model.Posteo;
import com.blog.blog.service.PosteoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posteos")
public class PosteoController {
    private PosteoService posteoService;

    @Autowired
    public PosteoController (PosteoService posteoService){
        this.posteoService=posteoService;
    }

    @GetMapping
    public List <Posteo> Listaposteos (){
        return  posteoService.obtenerPosteos();
    }

    @GetMapping("/{id}")
    public Posteo ListaposteosID (@PathVariable Long id){
        return  posteoService.obtenerPorID(id);
    }

    @PostMapping ("/crear")
    public ResponseEntity <String> guardarPosteo (@RequestBody Posteo posteo){
        posteoService.guardarPosteo(posteo);
        return ResponseEntity.ok("Posteo Guardado con exito :D");
    }


}
