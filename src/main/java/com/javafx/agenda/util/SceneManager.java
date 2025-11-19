package com.javafx.agenda.util;

import com.javafx.agenda.App;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class SceneManager {

    private static Stage primaryStage;

    public static void setPrimaryStage(Stage stage) {
        primaryStage = stage;
    }

    public static void loadScene(String fxmlFileName, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("view/" + fxmlFileName));
            Parent root = loader.load();

            Scene scene = new Scene(root);
            primaryStage.setTitle(title);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            System.err.println("Erro ao carregar a cena: " + fxmlFileName);
            e.printStackTrace();
        }
    }

    public static void loadScene(String fxmlFileName, String title, Object controller) {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("view/" + fxmlFileName));
            loader.setController(controller);
            Parent root = loader.load();

            Scene scene = new Scene(root);
            primaryStage.setTitle(title);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            System.err.println("Erro ao carregar a cena com controller customizado: " + fxmlFileName);
            e.printStackTrace();
        }
    }
}
