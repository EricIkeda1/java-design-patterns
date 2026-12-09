package com.ericikeda.designpatterns.service;

import com.ericikeda.designpatterns.model.Cliente;

import java.util.List;

public interface ClienteService {
    Cliente cadastrar(Cliente cliente);
    List<Cliente> listar();
    Cliente buscarPorId(Long id);
    Cliente atualizar(Long id, Cliente dados);
    void excluir(Long id);
}
