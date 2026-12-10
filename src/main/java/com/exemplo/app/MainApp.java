package com.exemplo.app;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class MainApp extends Application {

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Override
    public void start(Stage stage) {
        Label title = new Label("Java 21 + JavaFX + SQLite + BigDecimal + java.time");
        title.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        TextField valorA = new TextField();
        valorA.setPromptText("Valor A (ex: 10.50)");

        TextField valorB = new TextField();
        valorB.setPromptText("Valor B (ex: 2.30)");

        Label resultado = new Label("Resultado: -");
        Label dataLabel = new Label("Data (java.time): " + LocalDate.now().format(DATE_FMT));

        Button somar = new Button("Somar com BigDecimal");
        somar.setOnAction(e -> {
            try {
                BigDecimal a = new BigDecimal(valorA.getText().trim());
                BigDecimal b = new BigDecimal(valorB.getText().trim());
                BigDecimal soma = a.add(b).setScale(2, RoundingMode.HALF_UP);
                resultado.setText("Resultado: " + soma.toPlainString());
            } catch (NumberFormatException ex) {
                resultado.setText("Resultado: informe números válidos (use ponto como separador decimal).");
            }
        });

        Button testarDb = new Button("Testar SQLite");
        testarDb.setOnAction(e -> {
            try {
                String msg = Database.smokeTest();
                resultado.setText("SQLite: " + msg);
            } catch (Exception ex) {
                resultado.setText("Erro SQLite: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        VBox root = new VBox(10, title, valorA, valorB, somar, testarDb, resultado, dataLabel);
        root.setPadding(new Insets(16));

        stage.setTitle("Projeto Base - Java 21");
        stage.setScene(new Scene(root, 560, 320));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
