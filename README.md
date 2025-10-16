# Implementação do Padrão de Projeto: Decorator

O Decorator é um padrão de projeto estrutural que permite adicionar novas responsabilidades a objetos individuais de forma dinâmica e transparente, sem alterar o código de suas classes. Ele é uma alternativa flexível à herança para estender a funcionalidade.

Os componentes principais do padrão são:

- **Componente (Interface):** Define a interface para os objetos que podem ter responsabilidades adicionadas
- **Componente Concreto:**  A classe que implementa a interface do Componente e é o objeto base que será decorado
- **Decorator Abstrato:** Mantém uma referência ao objeto Componente e implementa a interface do Componente. Ele delega as chamadas para o objeto Componente
- **Decorator Concreto:** Adiciona responsabilidades ao Componente. Ele estende o Decorator Abstrato e implementa o comportamento adicional antes e/ou depois de delegar a chamada ao objeto Componente


## Cenário Aplicado: Aluguel de Veiculos
Para esta implementação, foi escolhido o cenário de aluguel de veículos. A ideia é que um Veículo (Componente Concreto) tenha um custo de diária base, e serviços opcionais (Decorators Concretos) possam ser adicionados dinamicamente, modificando o custo total e a descrição do aluguel.

A estrutura ficou definida da seguinte forma:
- Componente (Interface): Veiculo (Define getCustoDiaria() e getDescricao())
- Componente Concreto: CarroPopular 
- Decorator Abstrato: VeiculoDecorator 
- Decorators Concretos: GPS, SeguroTotal, CadeiraBebe

### Estrutura do Projeto
O projeto foi organizado utilizando a estrutura padrão do Maven.

```
├──pom.xml
└──src/
    ├── main/java/padroescriacao/decorator/
    │   └── Veiculo.java               # Interface Componente
    │   └── CarroPopular.java
    │   └── VeiculoDecorator.java
    │   └── GPS.java
    │   └── SeguroTotal.java
    │   └── CadeiraBebe.java
    └── test/java/padroescriacao/decorator/
        └── VeiculoTest.java  
```

### Diagrama
![Diagrama Decorator](diagrama_decorator.png)

### Tecnologias Utilizadas
- Java 11: Linguagem de programação principal.
- Maven 3.8+: Ferramenta de automação de build e gerenciamento de dependências.
- JUnit 5: Framework para a escrita e execução de testes unitários.