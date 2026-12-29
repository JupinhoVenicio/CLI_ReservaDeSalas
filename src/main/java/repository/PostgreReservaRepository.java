package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import classes.Reserva;
import classes.Sala;
import database.ConnectionFactory;

public class PostgreReservaRepository implements ReservaRepository {

    @Override

    public void atualizar(Reserva reserva) {
        String sql = "UPDATE reservas SET sala_id = ?, data = ?, horario_inicio = ?, horario_fim = ? WHERE id = ?";

        try (Connection conexao = ConnectionFactory.getConnection();
                PreparedStatement statement = conexao.prepareStatement(sql)) {

            statement.setInt(1, reserva.getSala().getId());
            statement.setObject(2, reserva.getData());
            statement.setObject(3, reserva.getHorarioInicio());
            statement.setObject(4, reserva.getHorarioFim());
            statement.setInt(5, reserva.getId());

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("\nErro ao atualizar dados da reserva.", e);
        }
    }

    @Override
    public Optional<Reserva> buscarPorId(Integer id) {
        String sql = "SELECT reservas.id, reservas.data, reservas.horario_inicio, reservas.horario_fim, salas.id AS sala_id, salas.nome, salas.capacidade, salas.temprojetor FROM reservas JOIN salas ON reservas.sala_id = salas.id WHERE reservas.id = ?";
    try (Connection conexao = ConnectionFactory.getConnection();
        PreparedStatement statement = conexao.prepareStatement(sql)){

        statement.setInt(1, id);

        try (ResultSet rs = statement.executeQuery()) {
            if(rs.next()){
                Sala sala = new Sala(rs.getInt("sala_id"), rs.getString("nome"), rs.getInt("capacidade"),
                        rs.getBoolean("temprojetor"));
                Reserva reserva = new Reserva(rs.getInt("id"), sala, rs.getObject("data", LocalDate.class),
                        rs.getObject("horario_inicio", LocalTime.class), rs.getObject("horario_fim", LocalTime.class));
                        return Optional.of(reserva);
            }
        } 
        }catch (SQLException e){
            throw new RuntimeException("\nErro ao buscar reserva por ID.", e);
        }
        return Optional.empty();
    }
    

    @Override
    public List<Reserva> buscarPorSalaEData(Sala sala, LocalDate data) {
        String sql = "SELECT reservas.id, reservas.data, reservas.horario_inicio, reservas.horario_fim, salas.id AS sala_id, salas.nome, salas.capacidade, salas.temprojetor FROM reservas JOIN salas ON reservas.sala_id = salas.id WHERE reservas.sala_id = ? AND reservas.data = ? ORDER BY reservas.horario_inicio";
        List<Reserva> reservas = new ArrayList<Reserva>();
        try (Connection conexao = ConnectionFactory.getConnection();
                PreparedStatement statement = conexao.prepareStatement(sql);
                ) {

statement.setInt(1,sala.getId());
statement.setObject(2,data);


            try (ResultSet rs = statement.executeQuery()) {
            while(rs.next()){
                
                Reserva reserva = new Reserva(rs.getInt("id"), sala, rs.getObject("data", LocalDate.class),
                        rs.getObject("horario_inicio", LocalTime.class), rs.getObject("horario_fim", LocalTime.class));
                        reservas.add(reserva);
            }
            return reservas;
        } 
        } catch (SQLException e) {
            throw new RuntimeException("\nErro ao tentar listar reservas.", e);
        }
        
    }

    @Override
    public boolean existePorSalaID(Integer sala_id) {
        String sql = "SELECT 1 FROM reservas WHERE sala_id = ? LIMIT 1";
        try (Connection conexao = ConnectionFactory.getConnection();
                PreparedStatement statement = conexao.prepareStatement(sql)) {

            statement.setInt(1, sala_id);

            try (ResultSet rs = statement.executeQuery()) {
                return rs.next();

            }

        } catch (SQLException e) {
            throw new RuntimeException("\nErro ao verificar existência de ID da sala.", e);
        }
        
    }

    @Override
    public List<Reserva> listarTodas() {
        String sql = "SELECT reservas.id, reservas.data, reservas.horario_inicio, reservas.horario_fim, salas.id AS sala_id, salas.nome, salas.capacidade, salas.temprojetor FROM reservas JOIN salas ON reservas.sala_id = salas.id ORDER BY reservas.data, reservas.horario_inicio";
        List<Reserva> reservas = new ArrayList<Reserva>();
        try (Connection conexao = ConnectionFactory.getConnection();
                PreparedStatement statement = conexao.prepareStatement(sql);
                ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                Sala sala = new Sala(rs.getInt("sala_id"), rs.getString("nome"), rs.getInt("capacidade"),
                        rs.getBoolean("temprojetor"));
                Reserva reserva = new Reserva(rs.getInt("id"), sala, rs.getObject("data", LocalDate.class),
                        rs.getObject("horario_inicio", LocalTime.class), rs.getObject("horario_fim", LocalTime.class));
                reservas.add(reserva);
            }
            return reservas;
        } catch (SQLException e) {
            throw new RuntimeException("\nErro ao tentar listar reservas.", e);
        }
    }

    @Override
    public void remover(Integer id) {
        String sql = "DELETE FROM reservas WHERE id = ?";

        try (Connection conexao = ConnectionFactory.getConnection();
                PreparedStatement statement = conexao.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("\nErro ao tentar remover reserva.", e);
        }

    }

    @Override
    public void salvar(Reserva reserva) {
        String sql = "INSERT INTO reservas (sala_id, data, horario_inicio, horario_fim) VALUES (?, ?, ?,?)";

        try (Connection conexao = ConnectionFactory.getConnection();
                PreparedStatement statement = conexao.prepareStatement(sql)) {
            statement.setInt(1, reserva.getSala().getId());
            statement.setObject(2, reserva.getData());
            statement.setObject(3, reserva.getHorarioInicio());
            statement.setObject(4, reserva.getHorarioFim());

            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("\nErro ao salvar reserva.", e);
        }
    }

   
}
