package com.javafx.agenda.dao;

import com.javafx.agenda.model.Evento;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EventoDAO {

    public void inserir(Evento evento) {
        String sql = "INSERT INTO eventos(titulo, descricao, data_hora, local) VALUES(?, ?, ?, ?)";
        try (Connection conn = ConexaoSQLite.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, evento.getTitulo());
            stmt.setString(2, evento.getDescricao());
            stmt.setString(3, evento.getDataHoraString());
            stmt.setString(4, evento.getLocal());

            stmt.executeUpdate();

            // Obter o ID gerado manualmente, pois RETURN_GENERATED_KEYS não é suportado
            try (Statement stmtId = conn.createStatement();
                 ResultSet rs = stmtId.executeQuery("SELECT last_insert_rowid()")) {
                if (rs.next()) {
                    evento.setId(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao inserir evento: " + e.getMessage());
        }
    }

    public void atualizar(Evento evento) {
        String sql = "UPDATE eventos SET titulo = ?, descricao = ?, data_hora = ?, local = ? WHERE id = ?";
        try (Connection conn = ConexaoSQLite.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, evento.getTitulo());
            stmt.setString(2, evento.getDescricao());
            stmt.setString(3, evento.getDataHoraString());
            stmt.setString(4, evento.getLocal());
            stmt.setInt(5, evento.getId());

            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar evento: " + e.getMessage());
        }
    }

    public void deletar(int id) {
        String sql = "DELETE FROM eventos WHERE id = ?";
        try (Connection conn = ConexaoSQLite.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Erro ao deletar evento: " + e.getMessage());
        }
    }

    public List<Evento> buscarTodos() {
        String sql = "SELECT id, titulo, descricao, data_hora, local FROM eventos ORDER BY data_hora ASC";
        List<Evento> eventos = new ArrayList<>();

        try (Connection conn = ConexaoSQLite.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Evento evento = new Evento(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("descricao"),
                        Evento.parseDataHora(rs.getString("data_hora")),
                        rs.getString("local")
                );
                eventos.add(evento);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar eventos: " + e.getMessage());
        }
        return eventos;
    }

    public int contarEventosPorMes(int mes, int ano) {
        String sql = "SELECT COUNT(*) FROM eventos WHERE strftime('%Y', data_hora) = ? AND strftime('%m', data_hora) = ?";
        int count = 0;

        try (Connection conn = ConexaoSQLite.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, String.valueOf(ano));
            // Formata o mês para ter 2 dígitos (ex: 1 -> 01)
            stmt.setString(2, String.format("%02d", mes));

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    count = rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao contar eventos por mês: " + e.getMessage());
        }
        return count;
    }
}
