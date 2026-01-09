package br.com.ecommerce.entity;

import br.com.ecommerce.enums.Permissoes;

public abstract class Usuario {

    private Long id;
    private String user;
    private String senha;
    private Permissoes permissao;

    public Usuario(String user, String senha, Permissoes permissao) {
        this.user = user;
        this.senha = senha;
        this.permissao = permissao;
    }

    public Long getId() {
        return id;
    }

    public String getUser() {
        return user;
    }

    public Permissoes getPermissao() {
        return permissao;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public boolean senhaValida(String senhaDigitada) {
        return this.senha.equals(senhaDigitada);
    }
}
