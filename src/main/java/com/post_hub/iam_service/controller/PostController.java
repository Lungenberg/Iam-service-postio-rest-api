package com.post_hub.iam_service.controller;

import com.post_hub.iam_service.service.impl.PostServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/posts")
public class PostController {

    private final PostServiceImpl postServiceImpl;

    @Autowired
    public PostController(PostServiceImpl postServiceImpl) {
        this.postServiceImpl = postServiceImpl;
    }

    @PostMapping("/create")
    public ResponseEntity<String> createPost(@RequestBody Map<String, Object> requestBody) { //ожидаем, что тело запроса ключ-значение
        String title = (String) requestBody.get("title"); // данные, которые извлекаем из postman
        String content = (String) requestBody.get("content");

        String postContent = "Title: " + title + "\nContent: " + content + "\n";

        postServiceImpl.createPost(postContent); // сохраняем пост в PostService

        return new ResponseEntity<>("Post Created With Title: " + title, HttpStatus.OK); // возвращаем http ответ о том, что пост создан
    }
}
