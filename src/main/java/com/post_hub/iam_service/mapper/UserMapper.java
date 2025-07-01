package com.post_hub.iam_service.mapper;

import com.post_hub.iam_service.model.dto.user.UserDTO;
import com.post_hub.iam_service.model.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
        //imports = {DateTimeUtils.class, Object.class}
)

public interface UserMapper {

    @Mapping(source = "last_login", target = "lastLogin")
    UserDTO toUserDTO(User user);
}
