package com.bearzatto.cleanarchitecturecrud.aplication.usecase;

import com.bearzatto.cleanarchitecturecrud.domain.entity.Usuario;
import com.bearzatto.cleanarchitecturecrud.domain.repository.UsuarioRepository;

public class CriarUsuarioUseCase {
    private final UsuarioRepository usuarioRepository;

    public CriarUsuarioUseCase(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
    }
    public Usuario executar(String nome, String email){
        Usuario usuario = new Usuario(nome, email);
        return usuarioRepository.salvar(usuario);
    }
}
