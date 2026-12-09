package com.ericikeda.designpatterns.controller;

import com.ericikeda.designpatterns.model.Cliente;

public record ClienteResponse(
        Long id, String nome, String email, String cep,
        String logradouro, String complemento, String bairro, String cidade, String uf
) {
    public static ClienteResponse from(Cliente cliente) {
        return new ClienteResponse(
                cliente.getId(), cliente.getNome(), cliente.getEmail(), cliente.getCep(),
                cliente.getLogradouro(), cliente.getComplemento(), cliente.getBairro(),
                cliente.getCidade(), cliente.getUf()
        );
    }
}
