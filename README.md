# Java Design Patterns

Implementações práticas de **Design Patterns** com Java, começando pelos padrões clássicos do GoF e evoluindo para aplicações com Spring Boot.

O projeto tem finalidade educacional: cada padrão apresenta o problema que resolve, uma implementação pequena e testes automatizados.

## O que já está implementado

### Java puro - módulo `java-core`

| Categoria | Padrão | Exemplo |
|---|---|---|
| Criacional | Singleton | Configuração compartilhada com inicialização lazy e thread-safe |
| Comportamental | Strategy | Cálculo de descontos com algoritmos intercambiáveis |
| Estrutural | Facade | Fachada para controlar um sistema de home theater |

Cada implementação possui testes com JUnit 5.

## Tecnologias

- Java 21
- Maven
- JUnit 5
- GitHub Actions (integração contínua)

## Estrutura do projeto

```text
java-design-patterns/
├── .github/
│   └── workflows/
│       └── maven.yml
├── java-core/
│   ├── src/
│   │   ├── main/java/com/ericikeda/designpatterns/
│   │   │   ├── behavioral/strategy/
│   │   │   ├── creational/singleton/
│   │   │   ├── structural/facade/
│   │   │   └── PatternExamples.java
│   │   └── test/java/com/ericikeda/designpatterns/
│   └── pom.xml
├── pom.xml
└── README.md
```

## Como executar

**Pré-requisitos:** JDK 21 e Maven 3.9 ou superior.

1. Clone o repositório:
   ```bash
   git clone https://github.com/EricIkeda1/java-design-patterns.git
   cd java-design-patterns
   ```

2. Execute os testes:
   ```bash
   mvn clean verify
   ```

3. Para executar os exemplos no VS Code, abra `java-core/src/main/java/com/ericikeda/designpatterns/PatternExamples.java` e clique em **Run** acima do método `main`. A extensão Extension Pack for Java facilita essa execução.

## Entendendo os padrões

### Singleton
Garante um único objeto de configuração compartilhado. O exemplo utiliza a técnica *Initialization-on-demand holder*, aproveitando a garantia de inicialização thread-safe da JVM.

### Strategy
Permite trocar o algoritmo de desconto sem alterar o serviço de checkout. O exemplo inclui estratégias sem desconto e com percentual configurável.

### Facade
Fornece uma interface simplificada para coordenar projetor, áudio e reprodução de mídia. O cliente não precisa chamar cada subsistema manualmente.

## Próximas etapas

- [x] Singleton com Java puro
- [x] Strategy com Java puro
- [x] Facade com Java puro
- [x] Testes automatizados com JUnit 5
- [x] Pipeline de integração contínua
- [ ] Outros padrões GoF
- [ ] Aplicação prática com Spring Boot
- [ ] Documentação complementar e diagramas

## Referências

- [Desafio DIO - Design Patterns com Java: Dos Clássicos (GoF) ao Spring Framework](https://www.dio.me/)
- [Laboratório DIO - Padrões de Projeto com Java](https://github.com/digitalinnovationone/lab-padroes-projeto-java)
- [Laboratório DIO - Padrões de Projeto com Spring](https://github.com/digitalinnovationone/lab-padroes-projeto-spring)

Este repositório é uma implementação independente para estudo, inspirada nos conceitos e materiais de referência do desafio.

---

Desenvolvido por **[@EricIkeda1](https://github.com/EricIkeda1)**.
