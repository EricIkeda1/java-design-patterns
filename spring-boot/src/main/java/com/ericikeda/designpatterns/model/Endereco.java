package com.ericikeda.designpatterns.model;

public record Endereco(
        String cep,
        String logradouro,
        String complemento,
        String bairro,
        String cidade,
        String uf
) {}
