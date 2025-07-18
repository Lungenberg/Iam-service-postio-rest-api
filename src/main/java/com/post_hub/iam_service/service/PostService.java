package com.post_hub.iam_service.service;

import com.post_hub.iam_service.model.dto.post.PostDTO;
import com.post_hub.iam_service.model.dto.post.PostSearchDTO;
import com.post_hub.iam_service.model.request.post.PostRequest;
import com.post_hub.iam_service.model.request.post.PostSearchRequest;
import com.post_hub.iam_service.model.request.post.UpdatePostRequest;
import com.post_hub.iam_service.model.response.IamResponse;
import com.post_hub.iam_service.model.response.PaginationResponse;
import org.antlr.v4.runtime.misc.NotNull;
import org.springframework.data.domain.Pageable;

import java.nio.file.AccessDeniedException;

public interface PostService {

    IamResponse<PostDTO> getById(@NotNull Integer postId) throws AccessDeniedException;

    IamResponse<PostDTO> createPost(@NotNull PostRequest request, String username);
    // обёртка над данными DTO и мета информацией (статус, сообщеиня)

    IamResponse<PostDTO> updatePost(@NotNull Integer postId, @NotNull UpdatePostRequest updatePostRequest) throws AccessDeniedException;

    void softDeletePost(@NotNull Integer postId) throws AccessDeniedException;

    IamResponse<PaginationResponse<PostSearchDTO>> findAllPosts(Pageable pageable);
    // pageable - параметр spring, который автоматом обрабатывает параметр пагинации

    IamResponse<PaginationResponse<PostSearchDTO>> searchPosts(@NotNull PostSearchRequest request, Pageable pageable);
}


