package com.example.geminiassistant.repository;

import com.example.geminiassistant.model.UserModel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<UserModel,String> {
}
