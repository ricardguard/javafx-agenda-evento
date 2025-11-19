package com.javafx.agenda.controller;

import com.javafx.agenda.dao.EventoDAO;
import com.javafx.agenda.model.Evento;
import com.javafx.agenda.util.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

public class FormController {

    @FXML
    private TextField tituloField;
    @FXML
    private DatePicker dataPicker;
    @FXML
    private TextField horaField;
    @FXML
    private TextField localField;
    @FXML
    private TextArea descricaoArea;

    private Evento evento;
    private EventoDAO eventoDAO = new EventoDAO();

    // Método chamado ao carregar a cena para inicializar o formulário
    public void setEvento(Evento evento) {
        this.evento = evento;
        if (evento != null) {
            tituloField.setText(evento.getTitulo());
            dataPicker.setValue(evento.getDataHora().toLocalDate());
            horaField.setText(evento.getDataHora().toLocalTime().toString());
            localField.setText(evento.getLocal());
            descricaoArea.setText(evento.getDescricao());
        }
    }

    @FXML
    private void handleSalvar() {
        try {
            String titulo = tituloField.getText();
            LocalDate data = dataPicker.getValue();
            String horaStr = horaField.getText();
            String local = localField.getText();
            String descricao = descricaoArea.getText();

            if (titulo.isEmpty() || data == null || horaStr.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erro de Validação");
                alert.setHeaderText("Campos Obrigatórios");
                alert.setContentText("Por favor, preencha o Título, a Data e a Hora.");
                alert.showAndWait();
                return;
            }

            LocalTime hora = LocalTime.parse(horaStr);
            LocalDateTime dataHora = LocalDateTime.of(data, hora);

            if (evento == null) {
                // Novo Evento
                evento = new Evento(titulo, descricao, dataHora, local);
                eventoDAO.inserir(evento);
            } else {
                // Edição de Evento
                evento.setTitulo(titulo);
                evento.setDescricao(descricao);
                evento.setDataHora(dataHora);
                evento.setLocal(local);
                eventoDAO.atualizar(evento);
            }

            // Retorna para a tela principal
            SceneManager.loadScene("MainView.fxml", "Agenda de Eventos - Principal");

        } catch (DateTimeParseException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erro de Formato");
            alert.setHeaderText("Formato de Hora Inválido");
            alert.setContentText("Por favor, use o formato HH:mm para a hora.");
            alert.showAndWait();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleCancelar() {
        SceneManager.loadScene("MainView.fxml", "Agenda de Eventos - Principal");
    }
}
