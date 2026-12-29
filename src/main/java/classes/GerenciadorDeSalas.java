package classes;

import java.time.LocalTime;
import java.time.LocalDate;

import java.util.ArrayList;
import java.util.List;

import repository.ReservaRepository;
import repository.SalaRepository;

public class GerenciadorDeSalas {

    private final ReservaRepository reservaRepository;
    private final SalaRepository salaRepository;

    public GerenciadorDeSalas(ReservaRepository reservas, SalaRepository salas) {

        this.salaRepository = salas;

        this.reservaRepository = reservas;
    }

    public List<Reserva> buscarConflitos(Sala sala, LocalDate data, LocalTime horarioInicio, LocalTime horarioFim) {
        List<Reserva> conflitos = new ArrayList<>();

        for (Reserva index : reservaRepository.buscarPorSalaEData(sala, data)) {

            

                boolean fimNovoAntesDoInicioIndex = !horarioFim.isAfter(index.getHorarioInicio());
                boolean inicioNovoDepoisDofimIndex = !horarioInicio.isBefore(index.getHorarioFim());

                if (!(fimNovoAntesDoInicioIndex || inicioNovoDepoisDofimIndex)) {
                    conflitos.add(index);
                }

            
        }
        return conflitos;
    }

    private void verificarConflitos(Reserva nova, Reserva ignorada) {
        List<Reserva> conflitos = buscarConflitos(nova.getSala(), nova.getData(), nova.getHorarioInicio(),
                nova.getHorarioFim());
        for (Reserva r : conflitos) {
            if (r.getId().equals(ignorada.getId()))
                conflitos.remove(ignorada);
        }

        if (!(conflitos.isEmpty())) {
            throw new IllegalArgumentException(
                    "\nHorário em conflito com a(s) seguinte(s) reserva(s):\n" + listarConflitos(conflitos));
        }
    }

    private void verificarConflitos(Sala sala, LocalDate data, LocalTime horarioInicio, LocalTime horarioFim) {
        verificarConflitos(new Reserva(sala, data, horarioInicio, horarioFim), null);
    }

    private boolean existeSalaComNome(String nome) {
        return salaRepository.existePorNome(nome);
    }

    public void registrarSala(String nome, int capacidade, boolean temProjetor) {
        if (existeSalaComNome(nome)) {
            throw new IllegalArgumentException(
                    "\nNome de sala já está em uso.");
        }
        Sala sala = new Sala(nome, capacidade, temProjetor);

        salaRepository.salvar(sala);
    }

    public void registrarSala(Sala sala) {
        if (existeSalaComNome(sala.getNome())) {
            throw new IllegalArgumentException(
                    "\nNome de sala já está em uso.");
        }

        salaRepository.salvar(sala);
    }

    public void removerSala(Sala sala) {
        if (!reservaRepository.existePorSalaID(sala.getId())) {

            salaRepository.remover(sala.getId());
        } else {
            throw new IllegalArgumentException("\nSala contém reservas. Remova todas as reservas para excluir a sala.");
        }

    }

    public void editarSala(Sala sala, String nomeNovo, int capacidadeNova, boolean temProjetorNovo) {
        sala.validarNome(nomeNovo);
        sala.validarCapacidade(capacidadeNova);
        if (!sala.getNome().trim().equalsIgnoreCase(nomeNovo.trim()) && salaRepository.existePorNome(nomeNovo)) {
            throw new IllegalArgumentException(
                    "\nNome de sala já está em uso.");
        }
        sala.setNome(nomeNovo);
        sala.setCapacidade(capacidadeNova);
        sala.setProjetor(temProjetorNovo);
        salaRepository.atualizar(sala);
    }

    public void reservar(Sala sala, LocalDate data, LocalTime horarioInicio, LocalTime horarioFim) {

        verificarConflitos(sala, data, horarioInicio, horarioFim);
        Reserva reserva = new Reserva(sala, data, horarioInicio, horarioFim);

        reservaRepository.salvar(reserva);

    }

    public void desreservar(Reserva reserva) {

        reservaRepository.remover(reserva.getId());

    }

    public void editarReserva(Reserva reservaAntiga, LocalDate data, LocalTime horarioInicio, LocalTime horarioFim) {
        Reserva reservaNova = new Reserva(reservaAntiga.getId(), reservaAntiga.getSala(), data, horarioInicio,
                horarioFim);
        verificarConflitos(reservaNova, reservaAntiga);

        reservaRepository.atualizar(reservaNova);
    }

    public String listarSalas() {

        int i = 1;
        StringBuilder sb = new StringBuilder();
        for (Sala sala : salaRepository.listarTodas()) {

            sb.append("\n" + (i) + " - " + sala);
            i = i + 1;
        }
        return sb.toString();
    }

    public String listarReservas() {

        int i = 1;
        StringBuilder sb = new StringBuilder();
        for (Reserva reserva : reservaRepository.listarTodas()) {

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
        return salaRepository.listarTodas().size();
    }

    public int getSalasReservadasSize() {
        return reservaRepository.listarTodas().size();
    }

    public Sala getAtributosDaSala(int index) {
        return salaRepository.listarTodas().get(index);
    }

    public Reserva getAtributosDaReserva(int index) {
        return reservaRepository.listarTodas().get(index);
    }

    public List<Sala> getSalaList() {
        return salaRepository.listarTodas();
    }

    public List<Reserva> getReservaList() {
        return reservaRepository.listarTodas();
    }

    public boolean nenhumaSala() {
        return salaRepository.listarTodas().isEmpty();
    }

    public boolean nenhumaReserva() {
        return reservaRepository.listarTodas().isEmpty();
    }

    public boolean temReserva(Sala sala) {

        return reservaRepository.existePorSalaID(sala.getId());

    }
}
