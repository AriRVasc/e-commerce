package br.com.ecommerce.entity;

import br.com.ecommerce.enums.Permissoes;

public class Cliente extends Usuario {

    private String cpf;

    public Cliente(String user, String senha, String cpf) {
        super(user, senha, Permissoes.CLIENTE);
        this.cpf = cpf;
    }

    public String getCpf() {
        return cpf;
    }

}
