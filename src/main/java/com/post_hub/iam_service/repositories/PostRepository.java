package com.post_hub.iam_service.repositories;

import com.post_hub.iam_service.model.entities.Post;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// данный интерфейс позволяет взаимодействовать с базой данных без написания SQL запросов вручную
// наследуем готовый репозиторий с методами. Сущность Post и Integer, т.к. берём по номеру ID
public interface PostRepository extends JpaRepository<Post, Integer> {

    boolean existsByTitle(String title);
    // метод позволяет проверить, есть ли пост с таким заголовком в базе

    Optional<Post> findByIdAndDeletedFalse(Integer id);
    // говорим дай мне те записи только с отметкой true


}
