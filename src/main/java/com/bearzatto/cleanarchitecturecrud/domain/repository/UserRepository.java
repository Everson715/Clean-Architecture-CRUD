package com.bearzatto.cleanarchitecturecrud.domain.repository;

import com.bearzatto.cleanarchitecturecrud.domain.entity.User;

import java.util.Optional;
import java.util.List;

public interface UserRepository {

    User save(User user);

    Optional<User> findById(Long id);

    List<User> findAll();

    void deleteById(Long id);
}
