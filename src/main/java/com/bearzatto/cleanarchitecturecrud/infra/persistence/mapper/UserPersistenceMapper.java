package com.bearzatto.cleanarchitecturecrud.infra.persistence.mapper;

import com.bearzatto.cleanarchitecturecrud.domain.entity.User;
import com.bearzatto.cleanarchitecturecrud.infra.persistence.entity.UserJpaEntity;

public class UserPersistenceMapper {
    public static UserJpaEntity toJpaEntity(User user){
        return new UserJpaEntity(
                user.getId(), user.getEmail(), user.getName()
        );
    }
    public static User toDomain(UserJpaEntity entity){
        return new User(
                entity.getId(), entity.getEmail(), entity.getNome()
        );
    }
}
