package com.example.production_ready_feature.controller;


import com.example.production_ready_feature.entity.Post;
import com.example.production_ready_feature.service.PostService;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PostController {


   private final PostService postService;

   public PostController(PostService postService) {
       this.postService = postService;
   }




   @GetMapping("/post")
   @Secured("ADMIN")
   public List<Post> givePost() {
        return postService.giveAllPost();
    }

    @GetMapping("/post/{id}")
    @Secured({"ADMIN" , "USER"})
   public Post getPost(@PathVariable Integer id) {
       return postService.getPostByID(id);
   }

    @Secured("ADMIN")
    @PostMapping("/post")
    public Post doPost(@RequestBody Post post) {
        return postService.doPost(post);
    }

    @Secured("CREATOR")
    @PatchMapping("/post/{id}")
    public Post updatePost(@RequestBody Post post , @PathVariable Integer id) {
       return postService.putPost(post , id);
    }
}
