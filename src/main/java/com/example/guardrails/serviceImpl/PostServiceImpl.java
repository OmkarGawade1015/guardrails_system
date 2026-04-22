package com.example.guardrails.serviceImpl;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.guardrails.dto.CommentRequest;
import com.example.guardrails.dto.PostRequest;
import com.example.guardrails.model.Comment;
import com.example.guardrails.model.Post;
import com.example.guardrails.repository.CommentRepo;
import com.example.guardrails.repository.PostRepo;
import com.example.guardrails.service.GuardrailService;
import com.example.guardrails.service.NotificationService;
import com.example.guardrails.service.PostService;
import com.example.guardrails.service.RedisService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {
	

    @Autowired
	private PostRepo postRepository;
    @Autowired
    private CommentRepo commentRepository;
    @Autowired
    private GuardrailService guardrailService;
    @Autowired
    private RedisService redisService;
    @Autowired
    private NotificationService notificationService;

    @Override
    public Post createPost(PostRequest request) {

        Post post = new Post();
        post.setAuthorId(request.getAuthorId());
        post.setContent(request.getContent());
        post.setCreatedAt(LocalDateTime.now());

        return postRepository.save(post);
    }

    @Override
    public Comment addComment(Long postId, CommentRequest request) {

        // 🔥 GUARDRAILS FIRST (always)
        guardrailService.checkDepth(request.getDepthLevel());

        if (request.isBot()) {
            guardrailService.checkBotLimit(postId);
            guardrailService.checkCooldown(
                request.getAuthorId(),
                request.getTargetUserId()
            );

            redisService.incrementBy(
                "post:" + postId + ":virality_score",
                1
            );

        } else {
            redisService.incrementBy(
                "post:" + postId + ":virality_score",
                50
            );
        }

        Comment comment = new Comment();
        comment.setPostId(postId);
        comment.setAuthorId(request.getAuthorId());
        comment.setContent(request.getContent());
        comment.setDepthLevel(request.getDepthLevel());
        comment.setCreatedAt(LocalDateTime.now());

        Comment saved = commentRepository.save(comment);

        notificationService.handleNotification(
            request.getTargetUserId(),
            "New interaction"
        );

        return saved;
    }

    @Override
    public void likePost(Long postId) {
        redisService.incrementBy(
            "post:" + postId + ":virality_score",
            20
        );
    }

//	@Override
//	public Post createPost(PostRequest request) {
//		// TODO Auto-generated method stub
//		return null;
//	}
//
//	@Override
//	public Comment addComment(Long postId, CommentRequest request) {
//		// TODO Auto-generated method stub
//		return null;
//	}
}