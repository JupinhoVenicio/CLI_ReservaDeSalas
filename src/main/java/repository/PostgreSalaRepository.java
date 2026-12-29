package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import classes.Sala;
import database.ConnectionFactory;

public class PostgreSalaRepository implements SalaRepository {

    @Override
    public void atualizar(Sala sala) {
        String sql = "UPDATE salas SET nome = ?, capacidade = ?, temprojetor = ? WHERE id = ?";

        try (Connection conexao = ConnectionFactory.getConnection();
                PreparedStatement statement = conexao.prepareStatement(sql)) {
            statement.setString(1, sala.getNome());
            statement.setInt(2, sala.getCapacidade());
            statement.setBoolean(3, sala.temProjetor());
            statement.setInt(4, sala.getId());

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("\nErro ao atualizar dados da sala.", e);
        }

    }

    @Override
    public Optional<Sala> buscarPorId(Integer id) {
        String sql = "SELECT id, nome, capacidade, temprojetor FROM salas WHERE id = ?";

        try (Connection conexao = ConnectionFactory.getConnection();
                PreparedStatement statement = conexao.prepareStatement(sql)) {

            statement.setInt(1, id);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    Sala sala = new Sala(rs.getInt(1), rs.getString(2), rs.getInt(3), rs.getBoolean(4));
                    return Optional.of(sala);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("\nErro ao buscar sala por ID.", e);
        }
        return Optional.empty();
    }

    @Override
    public boolean existePorNome(String nome) {
        String sql = "SELECT id FROM salas WHERE LOWER(TRIM(nome)) = LOWER(TRIM(?))";

        try (Connection conexao = ConnectionFactory.getConnection();
                PreparedStatement statement = conexao.prepareStatement(sql)) {

            statement.setString(1, nome);

            try (ResultSet rs = statement.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            throw new RuntimeException("\nErro ao verificar existência de sala por nome.", e);
        }
    }

    @Override
    public List<Sala> listarTodas() {
        String sql = "SELECT id, nome, capacidade, temprojetor FROM salas ORDER BY id";
        List<Sala> salas = new ArrayList<Sala>();
        try (Connection conexao = ConnectionFactory.getConnection();
                PreparedStatement statement = conexao.prepareStatement(sql)) {

            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    Sala sala = new Sala(rs.getInt(1), rs.getString(2), rs.getInt(3), rs.getBoolean(4));
                    salas.add(sala);
                }
            }
            return salas;

        } catch (SQLException e) {
            throw new RuntimeException("\nErro ao listar salas.", e);
        }
    }

    @Override
    public void remover(Integer id) {
        String sql = "DELETE FROM salas WHERE id = ?";

        try (Connection conexao = ConnectionFactory.getConnection();
                PreparedStatement statement = conexao.prepareStatement(sql)) {
            statement.setInt(1,id);

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("\nErro ao tentar remover sala.", e);
        }

    }

    @Override
    public void salvar(Sala sala) {
        String sql = "INSERT INTO salas (nome, capacidade, temprojetor) VALUES (?, ?, ?)";

        try (Connection conexao = ConnectionFactory.getConnection();
                PreparedStatement statement = conexao.prepareStatement(sql)) {
            statement.setString(1, sala.getNome());
            statement.setInt(2, sala.getCapacidade());
            statement.setBoolean(3, sala.temProjetor());

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("\nErro ao salvar sala.", e);
        }
    }

}
