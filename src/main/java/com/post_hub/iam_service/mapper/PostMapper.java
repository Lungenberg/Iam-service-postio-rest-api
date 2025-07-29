package com.post_hub.iam_service.mapper;

import com.post_hub.iam_service.model.dto.post.PostDTO;
import com.post_hub.iam_service.model.dto.post.PostSearchDTO;
import com.post_hub.iam_service.model.entities.Post;
import com.post_hub.iam_service.model.entities.User;
import com.post_hub.iam_service.model.request.post.PostRequest;
import com.post_hub.iam_service.model.request.post.UpdatePostRequest;
import org.hibernate.type.descriptor.DateTimeUtils;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
        componentModel = "spring", // чтобы spring обрабатывал как bean
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        // если в исходном объекте (например, из запроса) какое-то поле null, маппер просто пропускает обновление целевого поля.
        imports = {DateTimeUtils.class, Object.class}
        // гарантия компилирования

)

public interface PostMapper { // для каждого поля сушности Post мы явно указываем куда его класть в PostDTO

    @Mapping(source = "user.username", target = "createdBy")
    PostDTO toPostDTO(Post post);

    @Mapping(target = "id", ignore = true) // т.к. генерится базой данных
    @Mapping(target = "created", ignore = true) // время добавляется по дефолту
    @Mapping(target = "updated", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(source = "user", target = "user")
    @Mapping(source = "createdBy", target = "createdBy")
    Post createPost(PostRequest postRequest, User user, String createdBy);
    // защищаем целостность данных и доверяем БД проставить первичный ключ и время

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "created", ignore = true)
    @Mapping(target = "updated", expression = "java(java.time.LocalDateTime.now())")
    void updatePost(@MappingTarget Post post, UpdatePostRequest request);
    // даём понять, что переданный объект post должен быть обновлён, а не заменён новым

    @Mapping(source = "deleted", target = "isDeleted")
    @Mapping(target = "createdBy", source = "user.username") // теперь при создании поста заполняется автоматически именем автора
    PostSearchDTO toPostSearchDTO(Post post);

}
