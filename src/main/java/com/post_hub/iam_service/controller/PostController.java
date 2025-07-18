package com.post_hub.iam_service.controller;
import com.post_hub.iam_service.model.constants.ApiLogMessage;
import com.post_hub.iam_service.model.dto.post.PostDTO;
import com.post_hub.iam_service.model.dto.post.PostSearchDTO;
import com.post_hub.iam_service.model.entities.Post;
import com.post_hub.iam_service.model.request.post.PostRequest;
import com.post_hub.iam_service.model.request.post.PostSearchRequest;
import com.post_hub.iam_service.model.request.post.UpdatePostRequest;
import com.post_hub.iam_service.model.response.IamResponse;
import com.post_hub.iam_service.model.response.PaginationResponse;
import com.post_hub.iam_service.service.PostService;
import com.post_hub.iam_service.utils.ApiUtils;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.nio.file.AccessDeniedException;
import java.security.Principal;

@Slf4j // добавляет логгер log для лучшей реализации логирования
@RestController // все методы возвращают тело ответа
@Validated
@RequiredArgsConstructor // генерация конструкторов
@RequestMapping("${end.point.posts}") // базовый путь для всех запросов

public class PostController {

    private final PostService postService;

    @GetMapping("${end.point.id}") // метод обрабатывает GET-запрос
    public ResponseEntity<IamResponse<PostDTO>> getPostById(
            @PathVariable(name = "id") Integer postId) throws AccessDeniedException {

        log.trace(ApiLogMessage.NAME_OF_CURRENT_METHOD.getValue(), ApiUtils.getMethodName());
        IamResponse<PostDTO> response = postService.getById(postId);
        return ResponseEntity.ok(response); // упаковывание в HTTP 200
    }

    @PostMapping("${end.point.create}")
    public ResponseEntity<IamResponse<PostDTO>> createPost(
            @RequestBody @Valid PostRequest postRequest, Principal principal) {
        // интерфейс principal автоматически содержит имя текущего пользователя
        log.trace(ApiLogMessage.NAME_OF_CURRENT_METHOD.getValue(), ApiUtils.getMethodName());

        IamResponse<PostDTO> response = postService.createPost(postRequest, principal.getName());
        return ResponseEntity.ok(response);
    }

    @PutMapping("${end.point.id}")
    public ResponseEntity<IamResponse<PostDTO>> updatePostById(
            @PathVariable(name = "id") Integer postId,
            @RequestBody @Valid UpdatePostRequest request) throws AccessDeniedException {

        log.trace(ApiLogMessage.NAME_OF_CURRENT_METHOD.getValue(), ApiUtils.getMethodName());

        IamResponse<PostDTO> updatedPost = postService.updatePost(postId, request);
        // вызываем updatePost из сервиса

        return ResponseEntity.ok(updatedPost);
    }

    @DeleteMapping("${end.point.id}")
    public ResponseEntity<IamResponse<PostDTO>> softDeletePostById(
            @PathVariable(name = "id") Integer postId) throws AccessDeniedException {

        log.trace(ApiLogMessage.NAME_OF_CURRENT_METHOD.getValue(), ApiUtils.getMethodName());

        postService.softDeletePost(postId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("${end.point.all}") // spring обрабатывает get запрос
    public ResponseEntity<IamResponse<PaginationResponse<PostSearchDTO>>> getAllPosts(
            @RequestParam(name = "page", defaultValue = "0") int page, // номер страницы
            @RequestParam(name = "limit", defaultValue = "10") int limit) {// лимит

        log.trace(ApiLogMessage.NAME_OF_CURRENT_METHOD.getValue(), ApiUtils.getMethodName()); // На уровне TRACE пишем в логи, что мы зашли в этот метод.
        // ResponseEntity<…> — универсальный «конверт» HTTP-ответа с кодом статуса и телом.
        // Обёртка IamResponse для стандартизированного JSON (статус, сообщение, данные).
        // Объект пагинации PaginationResponse с самим списком DTO и метаданными (страницы, размеры).

        Pageable pageable = PageRequest.of(page, limit);
        // Объект пагинации, состоящий из чисел страницы и лимита

        IamResponse<PaginationResponse<PostSearchDTO>> response = postService.findAllPosts(pageable);
        // Запрос отправляется дальше, чтобы достать из бд нужную страницу постов и упаковать в DTO

        return ResponseEntity.ok(response);
    }

    @PostMapping("${end.point.search}")
    public ResponseEntity<IamResponse<PaginationResponse<PostSearchDTO>>> searchPosts(
            @RequestBody @Valid PostSearchRequest request,
            @RequestParam(name = "page", defaultValue = "0") int page, // номер страницы
            @RequestParam(name = "limit", defaultValue = "10") int limit) {

        log.trace(ApiLogMessage.NAME_OF_CURRENT_METHOD.getValue(), ApiUtils.getMethodName());

        Pageable pageable = PageRequest.of(page, limit);

        IamResponse<PaginationResponse<PostSearchDTO>> response = postService.searchPosts(request, pageable);

        return ResponseEntity.ok(response);
    }
}
