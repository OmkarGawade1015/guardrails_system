package com.example.guardrails.service;

import com.example.guardrails.dto.CommentRequest;
import com.example.guardrails.dto.PostRequest;
import com.example.guardrails.model.Comment;
import com.example.guardrails.model.Post;

public interface PostService {

    Post createPost(PostRequest request);

    Comment addComment(Long postId, CommentRequest request);

    void likePost(Long postId);
}
