package com.post_hub.iam_service.repositories;

import com.post_hub.iam_service.model.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer>, JpaSpecificationExecutor<User> {

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
    // проверка на уникальность

    Optional<User> findByIdAndDeletedFalse(Integer id);

    Optional<User> findUserByEmailAndDeletedFalse(String email);
    // первый метод используется при логине юзера

    Optional<User> findUserByEmail(String email);
    // второй метод для просмотра пользователей администратором

    Optional<User> findByUsername(String username);
}
