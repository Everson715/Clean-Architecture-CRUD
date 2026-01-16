package com.bearzatto.cleanarchitecturecrud.application.usecase;

import com.bearzatto.cleanarchitecturecrud.domain.entity.User;
import com.bearzatto.cleanarchitecturecrud.domain.repository.UserRepository;

public class CreateUserUseCase {

    private final UserRepository userRepository;

    public CreateUserUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User execute(String name, String email) {
        User user = new User(null, name, email);
        return userRepository.save(user);
    }
}
