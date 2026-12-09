package com.ericikeda.designpatterns.service;

import com.ericikeda.designpatterns.model.Cliente;
import com.ericikeda.designpatterns.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ClienteServiceImpl implements ClienteService {
    private final ClienteRepository repository;
    private final EnderecoProvider enderecoProvider;

    public ClienteServiceImpl(ClienteRepository repository, EnderecoProvider enderecoProvider) {
        this.repository = repository;
        this.enderecoProvider = enderecoProvider;
    }

    @Override
    public Cliente cadastrar(Cliente cliente) {
        if (repository.existsByEmail(cliente.getEmail())) {
            throw new EmailJaCadastradoException(cliente.getEmail());
        }
        preencherEndereco(cliente);
        return repository.save(cliente);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Cliente> listar() {
        return repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Cliente buscarPorId(Long id) {
        return repository.findById(id).orElseThrow(() -> new ClienteNaoEncontradoException(id));
    }

    @Override
    public Cliente atualizar(Long id, Cliente dados) {
        Cliente cliente = buscarPorId(id);
        if (repository.existsByEmailAndIdNot(dados.getEmail(), id)) {
            throw new EmailJaCadastradoException(dados.getEmail());
        }
        cliente.atualizarDados(dados.getNome(), dados.getEmail(), dados.getCep());
        preencherEndereco(cliente);
        return repository.save(cliente);
    }

    @Override
    public void excluir(Long id) {
        Cliente cliente = buscarPorId(id);
        repository.delete(cliente);
    }

    private void preencherEndereco(Cliente cliente) {
        if (cliente.getCep() == null || cliente.getCep().isBlank()) return;
        enderecoProvider.buscarPorCep(cliente.getCep().replaceAll("\\D", ""))
                .ifPresent(cliente::atualizarEndereco);
    }
}
