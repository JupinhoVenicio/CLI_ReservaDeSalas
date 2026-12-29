package repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import classes.Sala;

public class InMemorySalaRepository implements SalaRepository {
    private List<Sala> salas = new ArrayList<>();
    int nextId = 1;

    @Override
    public void atualizar(Sala sala) {
        for (Sala s : salas) {
            if(s.getId().equals(sala.getId())){
                salas.set(salas.indexOf(s), sala);
                return;
            }
        }

    }

    @Override
    public Optional<Sala> buscarPorId(Integer id) {
        for (Sala s : salas) {
            if(s.getId().equals(id)){
                return Optional.of(s);
            }
        }
        return Optional.empty();
    }

    @Override
    public boolean existePorNome(String nome) {
        for (Sala s : salas) {
            if(s.getNome().equals(nome)){
                return true;
            }
        }
        return false;
    }

    @Override
    public List<Sala> listarTodas() {
        return salas;
    }

    @Override
    public void remover(Integer id) {
        for (Sala s : salas) {
            if(s.getId().equals(id)){
                salas.remove(s);
                return;
            }
        }

    }

    @Override
    public void salvar(Sala sala) {
        if (sala.getId() == null) {
            Sala salaComId = new Sala(
                    nextId++,
                    sala.getNome(),
                    sala.getCapacidade(),
                    sala.temProjetor());

            salas.add(salaComId);
        } else {
            salas.add(sala);
        }

    }

}
