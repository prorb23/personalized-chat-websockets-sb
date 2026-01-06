package com.rbslayer.chatpersonal.repository;

import com.rbslayer.chatpersonal.user.Status;
import com.rbslayer.chatpersonal.user.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface UserRepository extends MongoRepository<User, String> {
    List<User> findAllByStatus(Status status);
}
