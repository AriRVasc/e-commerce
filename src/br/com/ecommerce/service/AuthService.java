package br.com.ecommerce.service;

import br.com.ecommerce.entity.Usuario;
import br.com.ecommerce.repository.UsuarioRepository;

public class AuthService {

    private UsuarioRepository usuarioRepository;

    public AuthService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario autenticar(String user, String senha) {

        Usuario usuario = usuarioRepository.buscarPorUser(user);

        if (usuario == null || !usuario.senhaValida(senha)) {
            throw new IllegalArgumentException("Usuário ou senha inválidos");
        }

        return usuario;
    }
}
