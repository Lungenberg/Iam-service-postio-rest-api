package com.post_hub.iam_service.service;

import com.post_hub.iam_service.model.entities.RefreshToken;
import com.post_hub.iam_service.model.entities.User;

public interface RefreshTokenService {

    RefreshToken generateOrUpdateRefreshToken(User user);
    // основной метод. Метод вызывается при логине, чтобы у пользователя всегда был актуальный рефреш токен

    RefreshToken validateAndRefreshToken(String refreshToken);
    // проверка на валидность токена. Если да, то он обновляется


}
