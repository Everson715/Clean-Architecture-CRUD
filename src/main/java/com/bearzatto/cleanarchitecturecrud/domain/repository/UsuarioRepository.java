package com.bearzatto.cleanarchitecturecrud.domain.repository;

import com.bearzatto.cleanarchitecturecrud.domain.entity.Usuario;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UsuarioRepository {
    Usuario salvar(Usuario usuario);
    Optional<Usuario> bucarPorId(UUID id);
    List<Usuario> bucarTodos();
    void deletarPorId(UUID id);
}
