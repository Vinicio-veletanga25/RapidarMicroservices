package com.microservice.userService.repository;

import com.microservice.userService.entity.UserEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<UserEntity,String> {

}
