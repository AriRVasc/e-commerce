package br.com.ecommerce.repository;

import br.com.ecommerce.entity.Usuario;

import java.util.ArrayList;
import java.util.List;

public class UsuarioRepository {

    private List<Usuario> usuarios = new ArrayList<>();

    public void salvar(Usuario usuario) {
        usuarios.add(usuario);
    }

    public Usuario buscarPorUser(String user) {
        for (Usuario u : usuarios) {
            if (u.getUser().equals(user)) {
                return u;
            }
        }
        return null;
    }
}
