package com.javafx.agenda.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexaoSQLite {

    private static final String URL = "jdbc:sqlite:agenda.db";

    public static Connection conectar() {
        Connection conn = null;
        try {
            // Carrega o driver SQLite
            Class.forName("org.sqlite.JDBC");
            // Cria a conexão
            conn = DriverManager.getConnection(URL);
            System.out.println("Conexão com o banco de dados estabelecida.");
            inicializarBancoDeDados(conn);
        } catch (ClassNotFoundException e) {
            System.err.println("Driver SQLite não encontrado: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Erro ao conectar ao banco de dados: " + e.getMessage());
        }
        return conn;
    }

    private static void inicializarBancoDeDados(Connection conn) {
        String sql = "CREATE TABLE IF NOT EXISTS eventos (\n"
                + " id INTEGER PRIMARY KEY,\n"
                + " titulo TEXT NOT NULL,\n"
                + " descricao TEXT,\n"
                + " data_hora TEXT NOT NULL,\n"
                + " local TEXT\n"
                + ");";

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Tabela 'eventos' verificada/criada com sucesso.");
        } catch (SQLException e) {
            System.err.println("Erro ao inicializar o banco de dados: " + e.getMessage());
        }
    }

    public static void desconectar(Connection conn) {
        try {
            if (conn != null) {
                conn.close();
                System.out.println("Conexão com o banco de dados fechada.");
            }
        } catch (SQLException e) {
            System.err.println("Erro ao fechar a conexão: " + e.getMessage());
        }
    }
}
