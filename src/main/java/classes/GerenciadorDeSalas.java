package classes;

import java.time.LocalTime;
import java.time.LocalDate;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorDeSalas {
    private final List<Sala> salas = new ArrayList<>();
    private final List<Reserva> reservas = new ArrayList<>();

    public List<Reserva> buscarConflitos(Sala sala, LocalDate data, LocalTime horarioInicio, LocalTime horarioFim) {
        List<Reserva> conflitos = new ArrayList<>();

        for (Reserva index : reservas) {

            if (sala.equals(index.getSala()) && index.getData().isEqual(data)) {

                boolean fimNovoAntesDoInicioIndex = !horarioFim.isAfter(index.getHorarioInicio());
                boolean inicioNovoDepoisDofimIndex = !horarioInicio.isBefore(index.getHorarioFim());

                if (!(fimNovoAntesDoInicioIndex || inicioNovoDepoisDofimIndex)) {
                    conflitos.add(index);
                }

            }
        }
        return conflitos;
    }

    private void verificarConflitos(Reserva nova, Reserva ignorada) {
        List<Reserva> conflitos = buscarConflitos(nova.getSala(), nova.getData(), nova.getHorarioInicio(),
                nova.getHorarioFim());
        conflitos.remove(ignorada);
        if (!(conflitos.isEmpty())) {
            throw new IllegalArgumentException(
                    "\nHorário em conflito com a(s) seguinte(s) reserva(s):\n" + listarConflitos(conflitos));
        }
    }

    private void verificarConflitos(Sala sala, LocalDate data, LocalTime horarioInicio, LocalTime horarioFim) {
        verificarConflitos(new Reserva(sala, data, horarioInicio, horarioFim), null);
    }

    private boolean existeSalaComNome(String nome) {
        String nomeNormalizado = nome.trim();
        for (Sala s : salas) {
            if (nomeNormalizado.equalsIgnoreCase(s.getNome().trim())) {
                return true;
            }

        }
        return false;
    }

    public void registrarSala(String nome, int capacidade, boolean temProjetor) {
        if (existeSalaComNome(nome)) {
            throw new IllegalArgumentException(
                    "\nNome de sala já está em uso.");
        }
        Sala sala = new Sala(nome, capacidade, temProjetor);
        salas.add(sala);
    }

    public void registrarSala(Sala sala) {
        if (existeSalaComNome(sala.getNome())) {
            throw new IllegalArgumentException(
                    "\nNome de sala já está em uso.");
        }
        
        salas.add(sala);
    }

    public void removerSala(Sala sala) {
        if (!temReserva(sala)) {

            salas.remove(sala);
        } else {
            throw new IllegalArgumentException("\nSala contém reservas. Remova todas as reservas para excluir a sala.");
        }

    }

    public void editarSala(Sala sala, String nomeNovo, int capacidadeNova, boolean temProjetorNovo) {
        sala.validarNome(nomeNovo);
        sala.validarCapacidade(capacidadeNova);
        if (existeSalaComNome(sala.getNome())) {
            throw new IllegalArgumentException(
                    "\nNome de sala já está em uso.");
        }
        sala.setNome(nomeNovo);
        sala.setCapacidade(capacidadeNova);
        sala.setProjetor(temProjetorNovo);
    }

    public void reservar(Sala sala, LocalDate data, LocalTime horarioInicio, LocalTime horarioFim) {

        verificarConflitos(sala, data, horarioInicio, horarioFim);
        Reserva reserva = new Reserva(sala, data, horarioInicio, horarioFim);
        reservas.add(reserva);

    }

    public void desreservar(Reserva reserva) {

        reservas.remove(reserva);

    }

    public void editarReserva(Reserva reservaAntiga, LocalDate data, LocalTime horarioInicio, LocalTime horarioFim) {
        Reserva reservaNova = new Reserva(reservaAntiga.getSala(), data, horarioInicio, horarioFim);
        verificarConflitos(reservaNova, reservaAntiga);
        int posicao = reservas.indexOf(reservaAntiga);
        reservas.set(posicao, reservaNova);
    }

    public String listarSalas() {

        int i = 1;
        StringBuilder sb = new StringBuilder();
        for (Sala sala : salas) {

            sb.append("\n" + (i) + " - " + sala);
            i = i + 1;
        }
        return sb.toString();
    }

    public String listarReservas() {

        int i = 1;
        StringBuilder sb = new StringBuilder();
        for (Reserva reserva : reservas) {

            sb.append("\n" + (i) + " - " + reserva);
            i = i + 1;
        }

        return sb.toString();

    }

    public String listarConflitos(List<Reserva> conflitos) {

        StringBuilder sb = new StringBuilder();
        for (Reserva reserva : conflitos) {

            sb.append("\n" + reserva);

        }

        return sb.toString();
    }

    public int getSalasTotaisSize() {
        return salas.size();
    }

    public int getSalasReservadasSize() {
        return reservas.size();
    }

    public Sala getAtributosDaSala(int index) {
        return salas.get(index);
    }

    public Reserva getAtributosDaReserva(int index) {
        return reservas.get(index);
    }

    public List<Sala> getSalaList() {
        return salas;
    }

    public List<Reserva> getReservaList() {
        return reservas;
    }

    public boolean nenhumaSala() {
        return salas.isEmpty();
    }

    public boolean nenhumaReserva() {
        return reservas.isEmpty();
    }

    public boolean temReserva(Sala sala) {

        for (Reserva reserva : reservas) {

            if (reserva.getSala() == sala) {

                return true;

            }

        }
        return false;

    }
}
