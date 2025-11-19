package com.javafx.agenda;

import com.javafx.agenda.dao.ConexaoSQLite;
import com.javafx.agenda.util.SceneManager;
import javafx.application.Application;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        // Inicializa a conexão com o banco de dados (cria o arquivo se não existir)
        ConexaoSQLite.conectar();

        // Configura o SceneManager e carrega a tela de Login
        SceneManager.setPrimaryStage(stage);
        SceneManager.loadScene("LoginView.fxml", "Agenda de Eventos - Login");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
