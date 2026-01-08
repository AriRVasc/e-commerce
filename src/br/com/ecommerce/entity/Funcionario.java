package br.com.ecommerce.entity;

import br.com.ecommerce.enums.Permissoes;

public class Funcionario extends Usuario {

    private String funcao;

    public Funcionario(String user, String senha, String funcao) {
        super(user, senha, Permissoes.FUNCIONARIO);
        this.funcao = funcao;
    }

    public String getFuncao() {
        return funcao;
    }

    public void setFuncao(String funcao) {
        this.funcao = funcao;
    }
}
