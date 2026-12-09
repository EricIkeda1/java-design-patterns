package com.ericikeda.designpatterns.service;

import com.ericikeda.designpatterns.model.Endereco;

import java.util.Optional;

/**
 * Strategy: permite trocar a fonte de consulta de endereços sem alterar o serviço de clientes.
 */
public interface EnderecoProvider {
    Optional<Endereco> buscarPorCep(String cep);
}
