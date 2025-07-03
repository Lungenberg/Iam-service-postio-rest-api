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

    PostDTO toPostDTO(Post post);

    @Mapping(target = "id", ignore = true) // т.к. генерится базой данных
    @Mapping(target = "created", ignore = true) // время добавляется по дефолту
    // защищаем целостность данных и доверяем БД проставить первичный ключ и время.
    @Mapping(target = "user", source = "user")
    @Mapping(target = "createdBy", source = "user.username") // поле createdBy должно заполняться именем пользователя
    Post createPost(PostRequest postRequest, User user); // User user добавляет правило, что пост должен быть связан с пользователем

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "created", ignore = true)
    void updatePost(@MappingTarget Post post, UpdatePostRequest request);
    // даём понять, что переданный объект post должен быть обновлён, а не заменён новым

    @Mapping(source = "deleted", target = "isDeleted")
    @Mapping(target = "createdBy", source = "user.username") // теперь при создании поста заполняется автоматически именем автора
    PostSearchDTO toPostSearchDTO(Post post);

}
