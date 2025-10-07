package com.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.demo.models.AuthUser;

@Repository
public interface AuthUserRepository extends MongoRepository<AuthUser, String> {
    AuthUser findByEmail(String email);
}





