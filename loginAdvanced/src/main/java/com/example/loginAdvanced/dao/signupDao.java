package com.example.loginAdvanced.dao;

import com.example.loginAdvanced.entity.signupEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface signupDao extends MongoRepository <signupEntity, Integer>{
//    Optional<signupEntity> findByEmail(String user);  (it getting email from db but existByEmail just check email exist or not)

    boolean existsByEmail(String email);
    Optional<signupEntity> findByEmail(String email);

    default Optional<String> findRoleByEmail(String email) {
        return findByEmail(email)
                .map(signupEntity::getRole);
    }
}
