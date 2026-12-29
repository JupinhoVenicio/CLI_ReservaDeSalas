package repository;

import classes.Sala;
import java.util.List;
import java.util.Optional;

public interface SalaRepository {
    void salvar(Sala sala);
    List<Sala> listarTodas();
    Optional<Sala> buscarPorId(Integer id);
    boolean existePorNome(String nome);
    void atualizar(Sala sala);
    void remover(Integer id);
}
