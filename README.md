

# CLI - Reserva de Salas

Aplicação de linha de comando em **Java** para cadastrar salas e gerenciar reservas, sem permitir conflitos de horário. É um projeto de estudo de **Programação Orientada a Objetos**, que começou como meu primeiro projeto oficial e foi refatorado meses depois com o que aprendi no caminho (veja [Evolução do projeto](#evolução-do-projeto)).

![Menu principal do programa no terminal](docs/menu.png)

## Funcionalidades

- Cadastrar, listar, editar e remover salas (nome, capacidade e se tem projetor).
- Criar, listar, editar e cancelar reservas.
- Detecção de conflito de horário: ao tentar reservar um horário ocupado, o programa mostra **quais reservas** estão em conflito.
- Entrada de dados validada: o programa pede de novo em vez de quebrar quando o usuário digita algo inválido.

## Regras de negócio

- Uma sala precisa de nome (não vazio) e capacidade maior que zero. Uma sala pode ser reservada para uma só pessoa.
- Uma reserva pertence a uma sala e acontece em **um único dia**, com horário de início e de fim.
- O início deve ser anterior ao fim, e a reserva não pode começar no passado.
- Duas reservas da mesma sala no mesmo dia **não podem se sobrepor**. Reservas coladas são permitidas (uma das 10h às 12h e outra das 12h às 13h).
- Não é possível remover uma sala que tenha reservas.
- Editar uma reserva respeita as mesmas regras, e uma edição que falha deixa a reserva original intacta.

## Tecnologias

- Java 17
- Maven
- JUnit 5

## Como executar

Pré-requisitos: **JDK 17 ou superior** e **Maven** instalados.

Na pasta do projeto:

```bash
mvn compile
java -cp target/classes App
```

Para rodar os testes automatizados:

```bash
mvn test
```

## Estrutura do projeto

```
src/
├── main/java/
│   ├── App.java                      # menus e fluxo de telas
│   ├── classes/
│   │   ├── Sala.java                 # entidade, valida nome e capacidade
│   │   ├── Reserva.java              # entidade imutável, valida data e horários
│   │   └── GerenciadorDeSalas.java   # regras: conflitos, reservar, editar, remover   
│   ├── console/
│   │   └── Input.java                # leitura e validação da entrada do usuário
│   └── menuopcoes/
│       ├── MainMenu.java             # opções do menu principal
│       ├── ReservaMenu.java          # opções do menu de reservas
│       └── SalaMenu.java             # opções do menu de salas
└── test/java/classes/
    ├── GerenciadorDeSalasTest.java   # testes de conflito, edição, remoção e exceções
    ├── ReservaTest.java              # testes de validação de data e horários
    └── SalaTest.java                 # testes de validação de nome e capacidade

```

## Decisões de design

- **Entidades que não nascem inválidas.** `Sala` e `Reserva` validam seus dados no construtor, então qualquer código que as crie (terminal, testes, futuramente uma API) recebe a mesma proteção. O `Input` cuida só da experiência do usuário (pedir de novo), e não das regras.
- **`Reserva` imutável.** Seus campos são `final` e não há setters. Editar uma reserva significa criar e validar uma nova e só então trocá-la na lista, então a operação é definitiva.
- **A regra de conflito fica no gerenciador.** Só ele conhece todas as reservas, então a `Reserva` não precisa depender dele.
- **O gerenciador não imprime nada.** Ele devolve dados ou lança exceções, e o `App` decide como mostrar. Assim o mesmo núcleo pode ser usado por outra interface no futuro.
- **Reservas dentro de um único dia.** Simplifica a regra de conflito e atende o caso de uso. A limitação é que uma reserva não atravessa a meia-noite.

## Evolução do projeto

| Versão | Quando | O que tinha |
|---|---|---|
| **v1.0** | janeiro de 2026 | Menu no terminal, horários como número inteiro (0 a 23), status da sala controlado por um enum, leitura de dados espalhada pelo código |
| **v2.0** | novembro de 2026 | Estrutura Maven, entidades validadas no construtor, `Reserva` imutável com data e horários, classe `Input` com validação, conflitos listados ao usuário, edição de salas e reservas, `GerenciadorDeSalas` sem impressão |
| **v2.1** | dezembro de 2026 | Melhorias nas funções de editar, reservas não passam mais de um dia para o outro, testes unitários de `JUnit 5` |

## Próximos passos

- [ ] Persistência em banco de dados (interface `Repository`, SQL e JDBC)
- [ ] API REST com Spring Boot
- [ ] Interface web

## Autor

João Vítor Cardoso da Costa