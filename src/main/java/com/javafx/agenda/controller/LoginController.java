package com.javafx.agenda.controller;

import com.javafx.agenda.util.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    private TextField usuarioField;

    @FXML
    private PasswordField senhaField;

    @FXML
    private Label mensagemErro;

    @FXML
    private void handleLogin() {
        String usuario = usuarioField.getText();
        String senha = senhaField.getText();

        // Lógica de login simples (apenas para cumprir o requisito de tela de login)
        if ("admin".equals(usuario) && "123".equals(senha)) {
            mensagemErro.setText("");
            SceneManager.loadScene("MainView.fxml", "Agenda de Eventos - Principal");
        } else {
            mensagemErro.setText("Usuário ou senha inválidos.");
        }
    }
}
