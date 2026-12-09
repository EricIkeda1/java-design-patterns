package com.ericikeda.designpatterns.integration;

import com.ericikeda.designpatterns.model.Endereco;
import com.ericikeda.designpatterns.service.EnderecoProvider;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.Optional;

@Component
public class ViaCepEnderecoProvider implements EnderecoProvider {
    private final RestClient restClient;

    public ViaCepEnderecoProvider(RestClient.Builder builder) {
        this.restClient = builder.baseUrl("https://viacep.com.br/ws").build();
    }

    @Override
    public Optional<Endereco> buscarPorCep(String cep) {
        try {
            ViaCepResponse response = restClient.get()
                    .uri("/{cep}/json/", cep)
                    .retrieve()
                    .body(ViaCepResponse.class);

            if (response == null || Boolean.TRUE.equals(response.erro())) {
                return Optional.empty();
            }

            return Optional.of(new Endereco(
                    response.cep(), response.logradouro(), response.complemento(),
                    response.bairro(), response.localidade(), response.uf()
            ));
        } catch (RestClientException exception) {
            throw new ViaCepIndisponivelException("Não foi possível consultar o serviço ViaCEP.");
        }
    }
}
