
import java.time.LocalDate;

import java.time.LocalTime;


import classes.GerenciadorDeSalas;
import classes.Reserva;
import classes.Sala;
import console.Input;
import menuopcoes.MainMenu;
import menuopcoes.ReservaMenu;
import menuopcoes.SalaMenu;
import repository.PostgreReservaRepository;
import repository.PostgreSalaRepository;

public class App {

    private final GerenciadorDeSalas gerenciador;

    public App(GerenciadorDeSalas gerenciador) {
        this.gerenciador = gerenciador;
    }

    private void executarCadastrarSala() {

        try {

            String nome = Input.st("\n\nNome da Sala: ");

            int capacidade = Input.in("\n\nCapacidade da Sala (Pessoas): ");

            boolean projetor = Input.yn("\n\nTem projetor (Y/N)\nY = Sim\t\tN = Não");

            

            gerenciador.registrarSala(nome, capacidade, projetor);
            System.out.println("\nSala Cadastrada.");

        } catch (IllegalArgumentException e) {
            System.out.println("\n" + e.getMessage());
        }

    }

    private void executarEditarSala() {

        if (gerenciador.nenhumaSala() == true) {

            System.out.println("\nNenhuma sala foi cadastrada.");

        } else {

            int userInput;

            System.out.println(gerenciador.listarSalas());

            userInput = Input.in("\nEscolha uma sala (Número da Lista): ");

            if ((userInput - 1) < 0 || (userInput - 1) >= gerenciador.getSalasTotaisSize()) {
                System.out.println("Opção Inválida.");
            } else {

                Sala sala = gerenciador.getAtributosDaSala(userInput - 1);
                try {

                    String nome = Input.st("\n\nNome da Sala: ");

                    int capacidade = Input.in("\n\nCapacidade da Sala (Pessoas): ");

                    boolean projetor = Input.yn("\n\nTem projetor (Y/N)\nY = Sim\t\tN = Não");

                    gerenciador.editarSala(sala, nome, capacidade, projetor);
                    System.out.println("\nSala Editada.");

                } catch (IllegalArgumentException e) {
                    System.out.println("\n" + e.getMessage());
                }

            }

        }

    }

    private void executarRemoverSala() {

        if (gerenciador.nenhumaSala() == true) {

            System.out.println("\nNenhuma sala foi cadastrada.");

        } else {

            int userInput;

            System.out.println(gerenciador.listarSalas());

            userInput = Input.in("\nRemova uma sala (Número da Lista): ");

            if ((userInput - 1) < 0 || (userInput - 1) >= gerenciador.getSalasTotaisSize()) {
                System.out.println("Opção Inválida.");
            } else {

                Sala sala = gerenciador.getAtributosDaSala(userInput - 1);

                gerenciador.removerSala(sala);

            }

        }

    }

    private void executarListarSalas() {

        if (!gerenciador.nenhumaSala()) {
            System.out.println(gerenciador.listarSalas());

        } else {
            System.out.println("\nNenhuma sala foi cadastrada.");
        }

    }

    private void executarCriarReserva() {

        int userInput;

        if (gerenciador.nenhumaSala() == true) {

            System.out.println("\nNenhuma sala foi cadastrada.");

        } else {

            try {
                System.out.println(gerenciador.listarSalas());

                userInput = Input.in("\nEscolha uma sala (Número da Lista): ");

                if ((userInput - 1) < 0 || (userInput - 1) >= gerenciador.getSalasTotaisSize()) {
                    System.out.println("Opção Inválida.");
                } else {

                    Sala sala = gerenciador.getAtributosDaSala(userInput - 1);

                    LocalDate data = Input.ld("Insira a data da reserva (Ex.: 30-12-2026):\n\n");

                    LocalTime horarioInicio = Input
                            .lt("\nHorário de início no formato 24h (Ex.: 08:30 ou 8h30):\n\n");

                    LocalTime horarioFim = Input.lt("\nHorário de fim no formato 24h (Ex.: 08:30 ou 8h30):\n\n");

                    

                    gerenciador.reservar(sala, data, horarioInicio, horarioFim);
                    System.out.println("\nReserva Efetuada.");

                }

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());

            }
        }

    }

    private void executarEditarReserva() {
        int userInput;
        try {
            if (gerenciador.nenhumaReserva()) {

                System.out.println("\nNenhuma sala foi reservada.");

            } else {

                System.out.println(gerenciador.listarReservas());

                userInput = Input.in("\nEscolha uma reserva (Número da Lista)");

                if ((userInput - 1) < 0 || (userInput - 1) >= gerenciador.getSalasReservadasSize()) {
                    System.out.println("Opção Inválida.");
                } else {

                    Reserva reservaAntiga = gerenciador.getAtributosDaReserva(userInput - 1);

                    LocalDate data = Input.ld("Insira a nova data da reserva (Ex.: 31-12-2026):\n\n");

                    LocalTime horarioInicio = Input
                            .lt("\nNovo horário de início no formato 24h (Ex.: 09:30 ou 9h30):\n\n");

                    LocalTime horarioFim = Input.lt("\nNovo horário de fim no formato 24h (Ex.: 09:30 ou 9h30):\n\n");

                    gerenciador.editarReserva(reservaAntiga, data, horarioInicio, horarioFim);

                }

            }

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        }
    }

    private void executarCancelarReserva() {

        int userInput;
        try {
            if (gerenciador.nenhumaReserva()) {

                System.out.println("\nNenhuma sala foi reservada.");

            } else {

                System.out.println(gerenciador.listarReservas());

                userInput = Input.in("\nRemova uma reserva (Número da Lista)");

                if ((userInput - 1) < 0 || (userInput - 1) >= gerenciador.getSalasReservadasSize()) {
                    System.out.println("Opção Inválida.");
                } else {

                    Reserva reserva = gerenciador.getAtributosDaReserva(userInput - 1);

                    gerenciador.desreservar(reserva);
                    System.out.println("\nReserva Cancelada.");
                }

            }

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        }

    }

    private void executarListarReservas() {

        if (!gerenciador.nenhumaReserva()) {
            System.out.println(gerenciador.listarReservas());

        } else {
            System.out.println("\nNenhuma sala foi reservada.");
        }

    }

    public static void main(String[] args) throws Exception {
        PostgreReservaRepository postgreReservaRepository = new PostgreReservaRepository();
        PostgreSalaRepository postgreSalaRepository = new PostgreSalaRepository();
        new App(new GerenciadorDeSalas(postgreReservaRepository, postgreSalaRepository)).run();
    }

    private void run() {
        executarMainMenu();
    }

    private void executarMainMenu() {

        MainMenu opcaoEscolhida;

        do {

            System.out.println("\n-----Sistema de Reserva de Salas-----");

            for (MainMenu opcao : MainMenu.values()) {
                System.out.println("\n" + opcao.getId() + " - " + opcao.getLabel());
            }

            System.out.println("\n----------------------------------------");

            int userInput = Input.in("\nEscolha (Número da Lista): ");

            opcaoEscolhida = MainMenu.fromNum(userInput);

            if (opcaoEscolhida == null) {
                System.out.println("\nOpção Inválida.");

            } else {

                switch (opcaoEscolhida) {

                    case SALA_MENU:
                        executarSalaMenu();
                        break;
                    case RESERVA_MENU:
                        executarReservaMenu();
                        break;

                    case SAIR:
                        break;

                    default:

                }
            }

        } while (opcaoEscolhida != MainMenu.SAIR);

    }

    private void executarSalaMenu() {

        SalaMenu opcaoEscolhida;

        do {

            System.out.println("\n-----Opções de Salas-----");

            for (SalaMenu opcao : SalaMenu.values()) {
                System.out.println("\n" + opcao.getId() + " - " + opcao.getLabel());
            }

            System.out.println("\n----------------------------------------");

            int userInput = Input.in("\nEscolha (Número da Lista): ");

            opcaoEscolhida = SalaMenu.fromNum(userInput);

            if (opcaoEscolhida == null) {
                System.out.println("\nOpção Inválida.");

            } else {

                switch (opcaoEscolhida) {

                    case CADASTRAR_SALA:
                        executarCadastrarSala();
                        break;
                    case EDITAR_SALA:
                        executarEditarSala();
                        break;

                    case REMOVER_SALA:
                        executarRemoverSala();
                        break;

                    case LISTAR_SALA:
                        executarListarSalas();
                        break;

                    case VOLTAR:
                        break;

                    default:

                }
            }

        } while (opcaoEscolhida != SalaMenu.VOLTAR);

    }

    private void executarReservaMenu() {

        ReservaMenu opcaoEscolhida;

        do {

            System.out.println("\n-----Opções de Reservas-----");

            for (ReservaMenu opcao : ReservaMenu.values()) {
                System.out.println("\n" + opcao.getId() + " - " + opcao.getLabel());
            }

            System.out.println("\n----------------------------------------");

            int userInput = Input.in("\nEscolha (Número da Lista): ");

            opcaoEscolhida = ReservaMenu.fromNum(userInput);

            if (opcaoEscolhida == null) {
                System.out.println("\nOpção Inválida.");

            } else {

                switch (opcaoEscolhida) {

                    case CRIAR_RESERVA:
                        executarCriarReserva();
                        break;
                    case EDITAR_RESERVA:
                        executarEditarReserva();
                        break;

                    case CANCELAR_RESERVA:
                        executarCancelarReserva();
                        break;

                    case LISTAR_RESERVAS:
                        executarListarReservas();
                        break;

                    case VOLTAR:
                        break;

                    default:

                }
            }

        } while (opcaoEscolhida != ReservaMenu.VOLTAR);

    }

}
