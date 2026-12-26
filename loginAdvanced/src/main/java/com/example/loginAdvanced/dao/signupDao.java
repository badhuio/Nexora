package com.example.loginAdvanced.dao;

import com.example.loginAdvanced.entity.signupEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface signupDao extends JpaRepository <signupEntity, Integer>{
//    Optional<signupEntity> findByEmail(String user);  (it getting email from db but existByEmail just check email exist or not)

    boolean existsByEmail(String email);
    Optional<signupEntity> findByEmail(String email);

    @Query("SELECT s.role FROM signupEntity s WHERE s.email = ?1")
    Optional<String> findRoleByEmail(String email);
}
