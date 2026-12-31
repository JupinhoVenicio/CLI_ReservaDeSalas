# CLI - Reserva de Salas

Aplicação de linha de comando em **Java** para cadastrar salas e gerenciar reservas, sem permitir conflitos de horário. Os dados ficam salvos em um banco **PostgreSQL**. É um projeto de estudo de **Programação Orientada a Objetos** que começou como meu primeiro projeto oficial e foi refatorado meses depois com o que aprendi no caminho (veja [Evolução do projeto](#evolução-do-projeto)).

![Menu principal do programa no terminal](docs/menu.png)

## Funcionalidades

- Cadastrar, listar, editar e remover salas (nome, capacidade e se tem projetor).
- Criar, listar, editar e cancelar reservas.
- Detecção de conflito de horário: ao tentar reservar um horário ocupado, o programa mostra **quais reservas** estão em conflito.
- Persistência: salas e reservas continuam salvas depois que o programa é fechado.
- Entrada de dados validada: o programa pede de novo em vez de quebrar quando o usuário digita algo inválido.

## Regras de negócio

- Uma sala precisa de nome (não vazio, e sem repetir o nome de outra sala) e capacidade maior que zero. Uma sala pode ser reservada para uma só pessoa.
- Uma reserva pertence a uma sala e acontece em **um único dia**, com horário de início e de fim.
- O início deve ser anterior ao fim, e a reserva não pode começar no passado.
- Duas reservas da mesma sala no mesmo dia **não podem se sobrepor**. Reservas coladas são permitidas (uma das 10h às 12h e outra das 12h às 13h).
- Não é possível remover uma sala que tenha reservas.
- Editar uma reserva respeita as mesmas regras, e uma edição que falha deixa a reserva original intacta.

## Tecnologias

- Java 17
- Maven
- PostgreSQL (acesso via JDBC)
- JUnit 5

## Como executar

Pré-requisitos: **JDK 17 ou superior**, **Maven** e **PostgreSQL** instalado e em execução.

1. Crie o banco de dados:

   ```sql
   CREATE DATABASE reserva_salas;
   ```

2. Crie as tabelas com o script do projeto:

   ```bash
   psql -U <seu_usuario> -d reserva_salas -f src/main/resources/schema.sql
   ```

3. Configure a conexão: copie `src/main/resources/dbPropertiesExample.txt` para `src/main/resources/db.properties` e preencha a URL (a porta padrão do PostgreSQL é 5432), o usuário e a senha. Esse arquivo está no `.gitignore`, então suas credenciais não vão para o repositório.

4. Execute o programa:

   ```bash
   mvn compile exec:java "-Dexec.mainClass=App"
   ```

Para rodar os testes automatizados (eles **não precisam de banco de dados**):

```bash
mvn test
```

## Estrutura do projeto

```
src/
├── main/
│   ├── java/
│   │   ├── App.java                          # menus e fluxo de telas
│   │   ├── classes/
│   │   │   ├── Sala.java                     # entidade, valida nome e capacidade
│   │   │   ├── Reserva.java                  # entidade imutável, valida data e horários
│   │   │   └── GerenciadorDeSalas.java       # regras: conflitos, reservar, editar, remover
│   │   ├── repository/
│   │   │   ├── SalaRepository.java           # contratos de acesso aos dados
│   │   │   ├── ReservaRepository.java
│   │   │   ├── PostgreSalaRepository.java    # implementações com JDBC (PostgreSQL)
│   │   │   ├── PostgreReservaRepository.java
│   │   │   ├── InMemorySalaRepository.java   # implementações em memória (usadas nos testes)
│   │   │   └── InMemoryReservaRepository.java
│   │   ├── database/
│   │   │   └── ConnectionFactory.java        # abre a conexão a partir do db.properties
│   │   ├── console/
│   │   │   └── Input.java                    # leitura e validação da entrada do usuário
│   │   └── menuopcoes/
│   │       ├── MainMenu.java                 # opções do menu principal
│   │       ├── SalaMenu.java                 # opções do menu de salas
│   │       └── ReservaMenu.java              # opções do menu de reservas
│   └── resources/
│       ├── schema.sql                        # criação das tabelas
│       └── dbPropertiesExample.txt           # modelo do arquivo de configuração
└── test/java/classes/
    ├── GerenciadorDeSalasTest.java           # conflitos, edição, remoção e exceções
    ├── ReservaTest.java                      # validação de data e horários
    └── SalaTest.java                         # validação de nome e capacidade
```

## Decisões de design

- **Entidades que não nascem inválidas.** `Sala` e `Reserva` validam seus dados no construtor, então qualquer código que as crie (terminal, testes, futuramente uma API) recebe a mesma proteção. O `Input` cuida só da experiência do usuário (pedir de novo), e não das regras.
- **`Reserva` imutável.** Seus campos são `final` e não há setters. Editar uma reserva significa criar e validar uma nova e só então gravá-la no lugar da antiga, então a operação é tudo ou nada.
- **Padrão Repository.** O `GerenciadorDeSalas` conhece apenas as interfaces `SalaRepository` e `ReservaRepository`, recebidas pelo construtor. Em produção entram as versões PostgreSQL, e nos testes entram as versões em memória, então as regras de negócio são testadas sem banco.
- **A regra de conflito fica no gerenciador.** Só ele enxerga as reservas de uma sala, então a `Reserva` não precisa depender dele.
- **O gerenciador não imprime nada.** Ele devolve dados ou lança exceções, e o `App` decide como mostrar. Assim o mesmo núcleo pode ser usado por outra interface no futuro.
- **Banco como segunda camada de proteção.** O `schema.sql` define chaves, nome de sala único, capacidade maior que zero, início antes do fim e `ON DELETE RESTRICT` (não apaga sala com reservas). As consultas usam `PreparedStatement`.
- **Credenciais fora do Git.** A conexão lê o `db.properties`, que está no `.gitignore`. O repositório traz só um arquivo de exemplo.
- **Reservas dentro de um único dia.** Simplifica a regra de conflito e atende o caso de uso. A limitação é que uma reserva não atravessa a meia-noite.

## Limitações conhecidas

- O conflito de horário é verificado pela aplicação, e não por uma restrição do banco. Dois usuários usando o sistema ao mesmo tempo poderiam, em teoria, reservar o mesmo horário.
- Cada operação abre uma nova conexão com o banco, sem pool de conexões.
- Interface apenas em terminal.

## Evolução do projeto

| Versão | Quando | O que tinha |
|---|---|---|
| **v1.0.0** | janeiro de 2026 | Menu no terminal, horários como número inteiro (0 a 23), status da sala controlado por um enum, leitura de dados espalhada pelo código |
| **v2.0.0** | novembro de 2026 | Estrutura Maven, entidades validadas no construtor, `Reserva` imutável, classe `Input` com validação, conflitos listados ao usuário, edição de salas e reservas, `GerenciadorDeSalas` sem impressão |
| **v2.1.0** | dezembro de 2026 | Melhorias nas funções de editar, reservas dentro de um único dia, testes unitários com JUnit 5 |
| **v3.0.0** | dezembro de 2026 | Persistência em PostgreSQL com JDBC, padrão Repository (versões PostgreSQL e em memória), script `schema.sql`, configuração de conexão fora do Git |

## Próximos passos

- [ ] Testes de integração com o banco de dados
- [ ] Integração contínua com GitHub Actions rodando `mvn test`
- [ ] API REST com Spring Boot
- [ ] Interface web

## Autor

João Vítor Cardoso da Costa