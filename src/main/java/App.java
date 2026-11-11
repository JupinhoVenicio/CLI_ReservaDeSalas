
import java.time.LocalDateTime;
import java.util.List;

import classes.GerenciadorDeSalas;
import classes.Reserva;
import classes.Sala;
import console.Input;
import menuopcoes.MainMenu;
import menuopcoes.ReservaMenu;
import menuopcoes.SalaMenu;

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

            Sala salaNova = new Sala(nome, capacidade, projetor);

            gerenciador.registrarSala(salaNova);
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

                Sala salaAntiga = gerenciador.getAtributosDaSala(userInput - 1);
                try {

                    String nome = Input.st("\n\nNome da Sala: ");

                    int capacidade = Input.in("\n\nCapacidade da Sala (Pessoas): ");

                    boolean projetor = Input.yn("\n\nTem projetor (Y/N)\nY = Sim\t\tN = Não");

                    Sala salaNova = new Sala(nome, capacidade, projetor);

                    gerenciador.editarSala(salaAntiga, salaNova);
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

                if (gerenciador.temReserva(sala)) {
                    System.out.println("\nSala contém reservas. Cancele todas para remover.");

                } else {
                    gerenciador.removerSala(sala);
                    System.out.println("\nSala Removida.");
                }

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

                    LocalDateTime dataHorarioInicio = Input
                            .ldt("\nHorário de Início no formato 24h (dd/MM/yyyy HH:mm):\n\n");

                    LocalDateTime dataHorarioFim = Input.ldt("\nHorário de Fim no formato 24h (dd/MM/yyyy HH:mm):\n\n");

                    List<Reserva> conflitos = gerenciador.buscarConflitos(sala, dataHorarioInicio, dataHorarioFim);

                    if (conflitos.isEmpty()) {
                        Reserva reserva = new Reserva(sala, dataHorarioInicio, dataHorarioFim);
                        gerenciador.reservar(reserva);
                        System.out.println("\nReserva Efetuada.");
                    } else {
                        System.out.println("\nHorário em conflito com a(s) seguinte(s) reserva(s):");
                        System.out.println(gerenciador.listarConflitos(conflitos));
                    }

                }

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());

            }
        }

    }

    private void executarEditarReserva(){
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

                    LocalDateTime dataHorarioInicio = Input
                            .ldt("\nHorário de Início no formato 24h (dd/MM/yyyy HH:mm):\n\n");

                    LocalDateTime dataHorarioFim = Input.ldt("\nHorário de Fim no formato 24h (dd/MM/yyyy HH:mm):\n\n");

                    gerenciador.editarReserva(reservaAntiga, dataHorarioInicio, dataHorarioFim);
                    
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
        new App(new GerenciadorDeSalas()).run();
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
