package com.javafx.agenda.controller;

import com.javafx.agenda.dao.EventoDAO;
import com.javafx.agenda.model.Evento;
import com.javafx.agenda.util.SceneManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

public class MainController {

    @FXML
    private TableView<Evento> eventosTable;
    @FXML
    private TableColumn<Evento, String> tituloColumn;
    @FXML
    private TableColumn<Evento, LocalDateTime> dataHoraColumn;
    @FXML
    private TableColumn<Evento, String> localColumn;
    @FXML
    private TableColumn<Evento, String> descricaoColumn;
    @FXML
    private VBox graficoContainer;

    private EventoDAO eventoDAO = new EventoDAO();
    private ObservableList<Evento> listaEventos = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Configuração das colunas da tabela
        tituloColumn.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        localColumn.setCellValueFactory(new PropertyValueFactory<>("local"));
        descricaoColumn.setCellValueFactory(new PropertyValueFactory<>("descricao"));

        // Formatação da coluna de data e hora
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        dataHoraColumn.setCellValueFactory(new PropertyValueFactory<>("dataHora"));
        dataHoraColumn.setCellFactory(column -> new javafx.scene.control.TableCell<Evento, LocalDateTime>() {
            @Override
            protected void updateItem(LocalDateTime item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(formatter.format(item));
                }
            }
        });

        carregarEventos();
        montarGrafico();
    }

    private void carregarEventos() {
        listaEventos.clear();
        List<Evento> eventos = eventoDAO.buscarTodos();
        listaEventos.addAll(eventos);
        eventosTable.setItems(listaEventos);
    }

    private void montarGrafico() {
        graficoContainer.getChildren().clear();

        final CategoryAxis xAxis = new CategoryAxis();
        final NumberAxis yAxis = new NumberAxis();
        final BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);

        barChart.setTitle("Eventos Agendados por Mês (Últimos 6 meses)");
        xAxis.setLabel("Mês/Ano");
        yAxis.setLabel("Número de Eventos");
        barChart.setLegendVisible(false);

        XYChart.Series<String, Number> series = new XYChart.Series<>();

        // Gera dados para os últimos 6 meses
        LocalDateTime agora = LocalDateTime.now();
        for (int i = 5; i >= 0; i--) {
            LocalDateTime data = agora.minusMonths(i);
            int mes = data.getMonthValue();
            int ano = data.getYear();
            int count = eventoDAO.contarEventosPorMes(mes, ano);
            String label = data.format(DateTimeFormatter.ofPattern("MMM/yy"));
            series.getData().add(new XYChart.Data<>(label, count));
        }

        barChart.getData().add(series);
        barChart.setPrefHeight(250);
        graficoContainer.getChildren().add(barChart);
    }

    @FXML
    private void handleNovoEvento() {
        SceneManager.loadScene("FormView.fxml", "Agenda de Eventos - Novo Evento");
    }

    @FXML
    private void handleEditarEvento() {
        Evento eventoSelecionado = eventosTable.getSelectionModel().getSelectedItem();
        if (eventoSelecionado != null) {
            // Carrega a tela de formulário e passa o evento para edição
            FormController controller = new FormController();
            controller.setEvento(eventoSelecionado);
            SceneManager.loadScene("FormView.fxml", "Agenda de Eventos - Editar Evento", controller);

        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Nenhuma Seleção");
            alert.setHeaderText("Nenhum Evento Selecionado");
            alert.setContentText("Por favor, selecione um evento na tabela para editar.");
            alert.showAndWait();
        }
    }

    @FXML
    private void handleDeletarEvento() {
        Evento eventoSelecionado = eventosTable.getSelectionModel().getSelectedItem();
        if (eventoSelecionado != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmação de Exclusão");
            alert.setHeaderText("Excluir Evento: " + eventoSelecionado.getTitulo());
            alert.setContentText("Tem certeza que deseja excluir este evento?");

            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                eventoDAO.deletar(eventoSelecionado.getId());
                carregarEventos(); // Recarrega a tabela
                montarGrafico(); // Atualiza o gráfico
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Nenhuma Seleção");
            alert.setHeaderText("Nenhum Evento Selecionado");
            alert.setContentText("Por favor, selecione um evento na tabela para deletar.");
            alert.showAndWait();
        }
    }
}
