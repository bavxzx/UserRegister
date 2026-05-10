package com.bavxzx.UserRegister.controller;


import com.bavxzx.UserRegister.model.User;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class RegisterController {

    private final EntityManager entityManager;

    public RegisterController(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @PostMapping
    @Transactional
    public User createUser(@RequestBody User user){
        entityManager.persist(user);
        return user;
    }

    @GetMapping
    public List<User> getAllUser(){
        return entityManager.createQuery("from User", User.class).getResultList();
    }
}
