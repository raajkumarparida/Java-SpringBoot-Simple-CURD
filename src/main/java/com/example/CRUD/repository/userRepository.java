package com.example.CRUD.repository;

import com.example.CRUD.model.userModel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface userRepository extends MongoRepository<userModel, String> {
}
