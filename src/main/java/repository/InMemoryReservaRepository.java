package repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import classes.Reserva;
import classes.Sala;

public class InMemoryReservaRepository implements ReservaRepository {
    private List<Reserva> reservas = new ArrayList<>();
    int nextId = 1;

    @Override
    public void atualizar(Reserva reserva) {
        for (Reserva r : reservas) {
            if (r.getId().equals(reserva.getId())) {
                reservas.set(reservas.indexOf(r), reserva);
                return;
            }
        }

    }

    @Override
    public Optional<Reserva> buscarPorId(Integer id) {
        for (Reserva r : reservas) {
            if (r.getId().equals(id)) {

                return Optional.of(r);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Reserva> buscarPorSalaEData(Sala sala, LocalDate data) {
        List<Reserva> reservasValidas = new ArrayList<>();
        for (Reserva r : reservas) {
            if (r.getSala().equals(sala) && r.getData().equals(data)) {

                reservasValidas.add(r);
            }
        }
        return reservasValidas;
    }

    @Override
    public boolean existePorSalaID(Integer sala_id) {
        for (Reserva r : reservas) {
            if (r.getSala().getId().equals(sala_id)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public List<Reserva> listarTodas() {
        return reservas;
    }

    @Override
    public void remover(Integer id) {
        for (Reserva r : reservas) {
            if (r.getId().equals(id)) {
                reservas.remove(r);
                return;
            }
        }

    }

    @Override

    public void salvar(Reserva reserva) {
        if (reserva.getId() == null) {
            Reserva reservaComId = new Reserva(
                    nextId++,
                    reserva.getSala(),
                    reserva.getData(),
                    reserva.getHorarioInicio(),
                    reserva.getHorarioFim());
            reservas.add(reservaComId);
        } else {
            reservas.add(reserva);
        }
    }

}
