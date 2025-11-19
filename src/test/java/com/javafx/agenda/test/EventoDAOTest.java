package com.javafx.agenda.test;

import com.javafx.agenda.dao.ConexaoSQLite;
import com.javafx.agenda.dao.EventoDAO;
import com.javafx.agenda.model.Evento;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.sql.Connection;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class EventoDAOTest {

    private EventoDAO eventoDAO;
    private static final String DB_NAME = "agenda.db";

    @BeforeEach
    void setUp() {
        // Garante que o banco de dados de teste esteja limpo
        File dbFile = new File(DB_NAME);
        if (dbFile.exists()) {
            dbFile.delete();
        }
        // A conexão inicializa o banco de dados e a tabela
        ConexaoSQLite.conectar();
        eventoDAO = new EventoDAO();
    }

    @AfterEach
    void tearDown() {
        // Limpa o banco de dados após cada teste
        File dbFile = new File(DB_NAME);
        if (dbFile.exists()) {
            dbFile.delete();
        }
    }

    @Test
    void testA_InserirEvento() {
        Evento evento = new Evento("Reunião de Projeto", "Discutir o escopo", LocalDateTime.now().plusDays(1), "Online");
        eventoDAO.inserir(evento);

        assertTrue(evento.getId() > 0, "O ID do evento deve ser gerado após a inserção.");

        List<Evento> eventos = eventoDAO.buscarTodos();
        assertEquals(1, eventos.size(), "Deve haver 1 evento no banco de dados.");
        assertEquals("Reunião de Projeto", eventos.get(0).getTitulo());
    }

    @Test
    void testB_AtualizarEvento() {
        // 1. Inserir
        Evento evento = new Evento("Evento Antigo", "Descrição Antiga", LocalDateTime.now().plusDays(2), "Local Antigo");
        eventoDAO.inserir(evento);

        // 2. Atualizar
        evento.setTitulo("Evento Novo");
        evento.setDescricao("Descrição Nova");
        eventoDAO.atualizar(evento);

        // 3. Verificar
        List<Evento> eventos = eventoDAO.buscarTodos();
        assertEquals(1, eventos.size());
        assertEquals("Evento Novo", eventos.get(0).getTitulo());
        assertEquals("Descrição Nova", eventos.get(0).getDescricao());
    }

    @Test
    void testC_DeletarEvento() {
        // 1. Inserir
        Evento evento = new Evento("Para Deletar", "Será removido", LocalDateTime.now().plusDays(3), "Local");
        eventoDAO.inserir(evento);
        assertEquals(1, eventoDAO.buscarTodos().size());

        // 2. Deletar
        eventoDAO.deletar(evento.getId());

        // 3. Verificar
        assertEquals(0, eventoDAO.buscarTodos().size(), "A lista de eventos deve estar vazia após a exclusão.");
    }

    @Test
    void testD_ContarEventosPorMes() {
        // Evento no mês atual
        LocalDateTime agora = LocalDateTime.now();
        Evento e1 = new Evento("Este Mês 1", "", agora, "");
        Evento e2 = new Evento("Este Mês 2", "", agora.plusHours(1), "");
        eventoDAO.inserir(e1);
        eventoDAO.inserir(e2);

        // Evento no próximo mês
        LocalDateTime proximoMes = agora.plusMonths(1);
        Evento e3 = new Evento("Próximo Mês", "", proximoMes, "");
        eventoDAO.inserir(e3);

        int mesAtual = agora.getMonthValue();
        int anoAtual = agora.getYear();
        int mesProximo = proximoMes.getMonthValue();
        int anoProximo = proximoMes.getYear();

        // Teste 1: Mês atual
        assertEquals(2, eventoDAO.contarEventosPorMes(mesAtual, anoAtual), "Deve contar 2 eventos no mês atual.");

        // Teste 2: Próximo mês
        assertEquals(1, eventoDAO.contarEventosPorMes(mesProximo, anoProximo), "Deve contar 1 evento no próximo mês.");

        // Teste 3: Mês sem eventos
        assertEquals(0, eventoDAO.contarEventosPorMes(agora.minusMonths(2).getMonthValue(), agora.minusMonths(2).getYear()), "Deve contar 0 eventos em um mês vazio.");
    }
}
