//package com.blog.blog.repository;
//
//import com.blog.blog.model.Posteo;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Repository;
//
//import java.util.ArrayList;
//import java.util.List;
//@Repository
//public class PosteoRepository implements IposteoRepository{
//
//    private List <Posteo> posteos = new ArrayList<>();
//
//    public PosteoRepository (){
//        posteos.add(new Posteo(1l,"Satanas","Mario Mendoza"));
//        posteos.add(new Posteo(2l,"Angeles y demonios","Dan Brown"));
//        posteos.add(new Posteo(3l,"Scorpion city","Mario Mendoza"));
//    }
//
//    @Override
//    public List<Posteo> findAll() {
//        return posteos;
//    }
//
//    @Override
//    public Posteo findById(long id) {
//        for (Posteo post:posteos){
//            if (post.getId()==id){
//                return post;
//            }
//        }
//        return null;
//    }
//
//    @Override
//    public void save(Posteo posteo) {
//        posteos.add(posteo);
//    }
//}
