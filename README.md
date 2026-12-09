# Java Design Patterns

Implementações práticas de **Design Patterns** com Java puro e Spring Boot, aplicadas em exemplos pequenos e executáveis.

O projeto tem finalidade educacional: demonstrar como os padrões ajudam a organizar o código, reduzir acoplamento e facilitar manutenção. Cada módulo aborda um contexto diferente.

## Módulos

### 1. Java puro — `java-core`

| Categoria | Padrão | Exemplo |
|---|---|---|
| Criacional | Singleton | Configuração compartilhada com inicialização lazy e thread-safe |
| Comportamental | Strategy | Cálculo de descontos com algoritmos intercambiáveis |
| Estrutural | Facade | Fachada para controlar um sistema de home theater |

As implementações possuem testes automatizados com JUnit 5.

### 2. Spring Boot — `spring-boot`

API REST de gerenciamento de clientes, inspirada no laboratório de padrões de projeto da DIO e atualizada para uma estrutura moderna com Spring Boot.

**Funcionalidades**
- Cadastro, listagem, consulta, atualização e exclusão de clientes.
- Persistência com Spring Data JPA e banco H2 em memória.
- Consulta de endereço pelo CEP usando a API pública ViaCEP.
- Validação dos dados recebidos e respostas padronizadas para erros.
- Testes de integração dos principais cenários da API.

**Padrões e conceitos aplicados**
- **Singleton:** os componentes gerenciados pelo Spring usam escopo singleton por padrão.
- **Strategy:** a interface `EnderecoProvider` permite substituir a fonte de consulta de endereços sem modificar a regra de clientes.
- **Facade:** `ClienteServiceImpl` centraliza o fluxo de cadastro e atualização, coordenando persistência e consulta de endereço.
- **Injeção de dependência:** dependências são recebidas por construtor, facilitando testes e manutenção.

## Tecnologias

- Java 21
- Maven
- Spring Boot 3.5.8
- Spring Web
- Spring Data JPA
- Jakarta Validation
- H2 Database
- JUnit 5 e Spring Boot Test
- GitHub Actions

## Estrutura do projeto

```text
java-design-patterns/
├── .github/workflows/maven.yml
├── java-core/
│   └── src/
│       ├── main/java/com/ericikeda/designpatterns/
│       └── test/java/com/ericikeda/designpatterns/
├── spring-boot/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/ericikeda/designpatterns/
│   │   │   │   ├── controller/
│   │   │   │   ├── integration/
│   │   │   │   ├── model/
│   │   │   │   ├── repository/
│   │   │   │   └── service/
│   │   │   └── resources/application.properties
│   │   └── test/java/com/ericikeda/designpatterns/
│   └── pom.xml
├── pom.xml
└── README.md
```

## Como executar

**Pré-requisitos:** JDK 21 e Maven 3.9 ou superior.

Clone o repositório e entre na pasta:

```bash
git clone https://github.com/EricIkeda1/java-design-patterns.git
cd java-design-patterns
```

Execute os testes de todos os módulos:

```bash
mvn clean verify
```

### Executar a API Spring Boot

Na raiz do projeto:

```bash
mvn -pl spring-boot spring-boot:run
```

A API ficará disponível em `http://localhost:8080`.

### Endpoints

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/api/clientes` | Cadastra um cliente |
| GET | `/api/clientes` | Lista os clientes |
| GET | `/api/clientes/{id}` | Consulta um cliente |
| PUT | `/api/clientes/{id}` | Atualiza um cliente |
| DELETE | `/api/clientes/{id}` | Exclui um cliente |

Exemplo de cadastro:

```json
{
  "nome": "Maria Silva",
  "email": "maria@email.com",
  "cep": "01001-000"
}
```

O endereço é preenchido quando o CEP é localizado pelo ViaCEP. Se a consulta não encontrar o CEP, o cliente ainda pode ser cadastrado sem os dados de endereço.

O console H2 para desenvolvimento está disponível em `http://localhost:8080/h2-console`:
- JDBC URL: `jdbc:h2:mem:clientesdb`
- User: `sa`
- Password: em branco

> O banco é em memória: os dados são reiniciados quando a aplicação é encerrada.

## Entendendo os padrões

### Singleton
Garante um único objeto de configuração compartilhado. No módulo Java puro, o exemplo utiliza *Initialization-on-demand holder*. No Spring, os beans são singleton por padrão dentro do contexto da aplicação.

### Strategy
Permite trocar o algoritmo ou serviço utilizado sem alterar quem o consome. No módulo Java puro, é aplicado ao cálculo de descontos. No Spring Boot, `EnderecoProvider` abstrai a consulta de CEP.

### Facade
Fornece uma interface simplificada para coordenar operações de subsistemas. No módulo Java puro, coordena os equipamentos de um home theater. Na API, o serviço de clientes organiza o fluxo entre repositório e provedor de endereço.

## Status do projeto

- [x] Singleton com Java puro
- [x] Strategy com Java puro
- [x] Facade com Java puro
- [x] Testes automatizados do módulo Java puro
- [x] Pipeline de integração contínua
- [x] API REST com Spring Boot
- [x] Persistência com Spring Data JPA e H2
- [x] Integração com ViaCEP
- [x] Validação e tratamento de erros
- [x] Testes de integração da API
- [ ] Outros padrões GoF

## Referências

- [Desafio DIO — Design Patterns com Java: dos clássicos (GoF) ao Spring Framework](https://www.dio.me/)
- [Laboratório DIO — Padrões de Projeto com Java](https://github.com/digitalinnovationone/lab-padroes-projeto-java)
- [Laboratório DIO — Padrões de Projeto com Spring](https://github.com/digitalinnovationone/lab-padroes-projeto-spring)
- [Documentação oficial do Spring Boot](https://docs.spring.io/spring-boot/)

Este repositório é uma implementação independente para estudo, inspirada nos conceitos e materiais de referência do desafio.

---

Desenvolvido por **[@EricIkeda1](https://github.com/EricIkeda1)**.
