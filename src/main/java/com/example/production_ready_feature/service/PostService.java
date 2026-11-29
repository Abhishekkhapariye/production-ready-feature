package com.example.production_ready_feature.service;


import com.example.production_ready_feature.entity.Post;
import com.example.production_ready_feature.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {

    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public Post doPost(Post post) {
        return postRepository.save(post);
    }

    public Post putPost(Post post , Integer id) {
        Post currentPost =  postRepository.findById(id).orElse(null);
        assert currentPost != null;
        currentPost.setTitle(post.getTitle());
        currentPost.setContent(post.getContent());

        return postRepository.save(currentPost);
    }

    public Post getPostByID(Integer id) {
        return postRepository.findById(id).orElse(null);
    }

    public List<Post> giveAllPost() {
        return postRepository.findAll();
    }
}
