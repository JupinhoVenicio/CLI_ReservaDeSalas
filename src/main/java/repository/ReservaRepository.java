package repository;

import classes.Sala;
import java.time.LocalDate;
import classes.Reserva;
import java.util.List;
import java.util.Optional;

public interface ReservaRepository {
    void salvar(Reserva reserva);
    List<Reserva> listarTodas();
    List<Reserva> buscarPorSalaEData(Sala sala, LocalDate data);
    Optional<Reserva> buscarPorId(Integer id);
    boolean existePorSalaID(Integer sala_id);
    void atualizar(Reserva reserva);
    void remover(Integer id);
}
