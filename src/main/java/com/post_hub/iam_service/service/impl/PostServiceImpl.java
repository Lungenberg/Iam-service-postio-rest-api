package com.post_hub.iam_service.service.impl;

import com.post_hub.iam_service.kafka.service.KafkaMessageService;
import com.post_hub.iam_service.mapper.PostMapper;
import com.post_hub.iam_service.model.constants.ApiErrorMessage;
import com.post_hub.iam_service.model.dto.post.PostDTO;
import com.post_hub.iam_service.model.dto.post.PostSearchDTO;
import com.post_hub.iam_service.model.entities.Post;
import com.post_hub.iam_service.model.entities.User;
import com.post_hub.iam_service.model.exception.DataExistException;
import com.post_hub.iam_service.model.exception.NotFoundException;
import com.post_hub.iam_service.model.request.post.PostRequest;
import com.post_hub.iam_service.model.request.post.PostSearchRequest;
import com.post_hub.iam_service.model.request.post.UpdatePostRequest;
import com.post_hub.iam_service.model.response.IamResponse;
import com.post_hub.iam_service.model.response.PaginationResponse;
import com.post_hub.iam_service.repositories.PostRepository;
import com.post_hub.iam_service.repositories.UserRepository;
import com.post_hub.iam_service.repositories.criteria.PostSearchCriteria;
import com.post_hub.iam_service.security.validation.AccessValidator;
import com.post_hub.iam_service.service.PostService;
import com.post_hub.iam_service.utils.ApiUtils;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;

import java.nio.file.AccessDeniedException;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final PostMapper postMapper;
    private final AccessValidator accessValidator;
    private final ApiUtils apiUtils;
    private final KafkaMessageService kafkaMessageService;
    // spring создаёт бит сервиса, а lombok генерирует конструктор с postRepository и postMapper

    @Override
    public IamResponse<PostDTO> getById (@NotNull Integer postId) throws AccessDeniedException {

        Post post = postRepository.findByIdAndDeletedFalse(postId) // поиск сущности в бд
                .orElseThrow(() -> new NotFoundException(ApiErrorMessage.POST_NOT_FOUND_BY_ID.getMessage(postId)));
//
//      Вместо этого
//        PostDTO postDTO = PostDTO.builder()
//                .id(post.getId())
//                .title(post.getTitle())
//                .content(post.getContent())
//                .likes(post.getLikes())
//                .created(post.getCreated())
//                .build();

        PostDTO postDTO = postMapper.toPostDTO(post); // преобразование Post в PostDTO

        return IamResponse.createSuccessful(postDTO); // упаковка в IamResponse
    }

    @Override
    public IamResponse<PostDTO> createPost(@NotNull PostRequest postRequest) {

        if (postRepository.existsByTitle(postRequest.getTitle())) {
            throw new DataExistException(ApiErrorMessage.POST_ALREADY_EXISTS.getMessage(postRequest.getTitle()));
        }
        // проверка на уже существующее название поста

        Integer userId = apiUtils.getUserIdFromAuthentication();

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UsernameNotFoundException(ApiErrorMessage.USERNAME_NOT_FOUND.getMessage(userId)));

        Post post = postMapper.createPost(postRequest, user, user.getUsername());
        // postMapper.createPost(postRequest) создаёт Post, заполняя поля, кроме id и created.

        post = postRepository.save(post);
        // сохранение в бд

        kafkaMessageService.sendPostCreatedMessage(user.getId(), post.getId());

        return IamResponse.createSuccessful(postMapper.toPostDTO(post)); // упаковка ответа для клиента
    }

    @Override
    public IamResponse<PostDTO> updatePost(@NotNull Integer postId, @NotNull UpdatePostRequest request) throws AccessDeniedException {

        Post post = postRepository.findByIdAndDeletedFalse(postId) // поиск сущности в бд
                .orElseThrow(() -> new NotFoundException(ApiErrorMessage.POST_NOT_FOUND_BY_ID.getMessage(postId)));
        // обработка случая если пост не был найден

        accessValidator.validateAdminOrOwnerAccess(post.getUser().getId());
        // перед тем, как вернуть пост пользователю проверяем, имеет ли он к нему доступ. Если нет, выбрасываем ошибку

        if (postRepository.existsByTitle(request.getTitle())) {
            throw new DataExistException(ApiErrorMessage.POST_ALREADY_EXISTS.getMessage(request.getTitle()));
        }

        postMapper.updatePost(post, request);

        post.setUpdated(LocalDateTime.now());

        post = postRepository.save(post);

        PostDTO postDTO = postMapper.toPostDTO(post);

        kafkaMessageService.sendPostUpdatedMessage(post.getUser().getId(), post.getId());

        return IamResponse.createSuccessful(postDTO);
    }

    @Override
    public void softDeletePost(Integer postId) throws AccessDeniedException {

        Post post = postRepository.findByIdAndDeletedFalse(postId) // поиск сущности в бд
                .orElseThrow(() -> new NotFoundException(ApiErrorMessage.POST_NOT_FOUND_BY_ID.getMessage(postId)));
        // обработка случая если пост не был найден

        accessValidator.validateAdminOrOwnerAccess(post.getUser().getId());
        // перед тем, как вернуть пост пользователю проверяем, имеет ли он к нему доступ. Если нет, выбрасываем ошибку

        post.setDeleted(true);
        postRepository.save(post);

        kafkaMessageService.sendPostDeletedMessage(post.getUser().getId(), post.getId());

        IamResponse.createSuccessful(postMapper.toPostDTO(post));
    }

    @Override
    public IamResponse<PaginationResponse<PostSearchDTO>> findAllPosts(Pageable pageable) {

        Page<PostSearchDTO> posts = postRepository.findAll(pageable)
                .map(postMapper::toPostSearchDTO);
        // получаем сырые данные из репозитория и сразу же переводим каждую сущность в DTO объект

        PaginationResponse<PostSearchDTO> paginationResponse = new PaginationResponse<>(
                posts.getContent(), // список DTO (объектов) на текущей странице
                new PaginationResponse.Pagination(
                        posts.getTotalElements(), // общее число страниц
                        pageable.getPageSize(), // размер страниц
                        posts.getNumber() + 1, // текущий номер
                        posts.getTotalPages()
                )
        );
        return IamResponse.createSuccessful(paginationResponse); // упаковка в единый ответ, возвращаем Iam респонс
    }

    @Override
    public IamResponse<PaginationResponse<PostSearchDTO>> searchPosts(PostSearchRequest request, Pageable pageable) {

        Specification<Post> specification = new PostSearchCriteria(request);
        Page<PostSearchDTO> posts = postRepository.findAll(specification, pageable)
                .map(postMapper::toPostSearchDTO);

        PaginationResponse<PostSearchDTO> response = PaginationResponse.<PostSearchDTO>builder()
                .content(posts.getContent())
                .pagination(PaginationResponse.Pagination.builder()
                        .total(posts.getTotalElements())
                        .limit(pageable.getPageSize())
                        .page(posts.getNumber() + 1)
                        .pages(posts.getTotalPages())
                        .build())
                .build();

        return IamResponse.createSuccessful(response);
    }
}
