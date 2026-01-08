package br.com.ecommerce.dto;

import br.com.ecommerce.enums.Permissoes;

public class ClienteDTO {
    public Long id;
    public String user;
    public String cpf;
    public Permissoes permissao;
}