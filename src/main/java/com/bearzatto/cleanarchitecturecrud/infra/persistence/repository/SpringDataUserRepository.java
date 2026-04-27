package com.bearzatto.cleanarchitecturecrud.infra.persistence.repository;

import com.bearzatto.cleanarchitecturecrud.infra.persistence.entity.UserJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataUserRepository extends JpaRepository<UserJpaEntity, Long> {

}
