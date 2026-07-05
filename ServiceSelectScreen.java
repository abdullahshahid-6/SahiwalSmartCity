package com.example.sahiwal.views;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;

// Ye pehli screen hai — user yahan service select karega
public class ServiceSelectScreen {

    // Stage = main window — hum isko agle screen pe pass karte rahenge
    private Stage stage;

    // Constructor — stage bahar se aata hai
    public ServiceSelectScreen(Stage stage) {
        this.stage = stage;
    }

    // show() — ye screen dikhao
    public void show() {

        // ── Main Layout ──
        // VBox = vertical box — cheezein upar se neeche lagti hain
        VBox mainBox = new VBox(20);
        mainBox.setAlignment(Pos.CENTER);
        mainBox.setPadding(new Insets(40));
        mainBox.setStyle("-fx-background-color: #f5f5f5;");

        // ── Top Header ──
        VBox header = createHeader();

        // ── Service Buttons ──
        Label selectLabel = new Label("Select a Service to Continue:");
        selectLabel.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        selectLabel.setTextFill(Color.web("#333"));

        // Buttons ka grid — 2 columns mein
        // GridPane = table jaisi layout
        GridPane grid = new GridPane();
        grid.setHgap(15); // horizontal gap
        grid.setVgap(15); // vertical gap
        grid.setAlignment(Pos.CENTER);

        // Services ki list
        // {Icon, Service Name}
        String[][] services = {
                {"🚌", "Bus Routes"},
                {"🛣️", "Road Projects"},
                {"💡", "Street Lights"},
                {"🗑️", "Waste Collection"},
                {"🏗️", "Public Property"}
        };

        // Har service ke liye button banao
        // i = row, j = column track karne ke liye
        int col = 0, row = 0;
        for (String[] service : services) {

            // Service button banao
            Button btn = createServiceButton(service[0], service[1]);

            // Button click pe next screen pe jao
            // service[1] = service ka naam (Bus Routes, etc.)
            String serviceName = service[1];
            btn.setOnAction(e -> goToRoleSelect(serviceName));

            // Grid mein daalo
            grid.add(btn, col, row);

            // Column aage karo — 2 ke baad row change
            col++;
            if (col == 2) { col = 0; row++; }
        }

        // Sab mainBox mein daalo
        mainBox.getChildren().addAll(header, selectLabel, grid);

        // ── Scene banao aur stage pe lagao ──
        // Scene = window ka content
        // 800x600 = width x height
        Scene scene = new Scene(mainBox, 800, 600);
        stage.setTitle("Sahiwal Smart City — Select Service");
        stage.setScene(scene);
        stage.show();
    }

    // ─────────────────────────────────────────
    // Header — Top pe title dikhao
    // ─────────────────────────────────────────
    private VBox createHeader() {
        VBox header = new VBox(5);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(0, 0, 20, 0));

        // Emoji icon
        Label icon = new Label("🏙️");
        icon.setFont(Font.font(50));

        // Main title
        Label title = new Label("SAHIWAL SMART CITY");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 26));
        title.setTextFill(Color.web("#145a32"));

        // Subtitle
        Label subtitle = new Label("Management System — Government of Punjab");
        subtitle.setFont(Font.font("Arial", 13));
        subtitle.setTextFill(Color.web("#666"));

        // Green line
        HBox line = new HBox();
        line.setPrefHeight(3);
        line.setMaxWidth(300);
        line.setStyle("-fx-background-color: #27ae60; -fx-background-radius: 2;");

        header.getChildren().addAll(icon, title, subtitle, line);
        return header;
    }

    // ─────────────────────────────────────────
    // Service Button banane ka helper
    // ─────────────────────────────────────────
    private Button createServiceButton(String icon, String name) {

        // VBox button ke andar — icon upar, naam neeche
        VBox box = new VBox(8);
        box.setAlignment(Pos.CENTER);
        box.setPrefSize(160, 100);

        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font(32));

        Label nameLabel = new Label(name);
        nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        nameLabel.setTextFill(Color.web("#145a32"));

        box.getChildren().addAll(iconLabel, nameLabel);

        // Button ke andar VBox daalo
        Button btn = new Button();
        btn.setGraphic(box);
        btn.setPrefSize(170, 110);
        btn.setStyle(
                "-fx-background-color: white;" +
                        "-fx-border-color: #d5e8d4;" +
                        "-fx-border-radius: 10;" +
                        "-fx-background-radius: 10;" +
                        "-fx-cursor: hand;"
        );

        // Hover effect
        btn.setOnMouseEntered(e -> btn.setStyle(
                "-fx-background-color: #e8f5e9;" +
                        "-fx-border-color: #27ae60;" +
                        "-fx-border-radius: 10;" +
                        "-fx-background-radius: 10;" +
                        "-fx-cursor: hand;" +
                        "-fx-border-width: 2;"
        ));
        btn.setOnMouseExited(e -> btn.setStyle(
                "-fx-background-color: white;" +
                        "-fx-border-color: #d5e8d4;" +
                        "-fx-border-radius: 10;" +
                        "-fx-background-radius: 10;" +
                        "-fx-cursor: hand;"
        ));

        return btn;
    }

    // ─────────────────────────────────────────
    // Next Screen pe Jao — Role Select
    // ─────────────────────────────────────────
    private void goToRoleSelect(String serviceName) {
        // Service naam pass karo agle screen pe
        // Wahan Admin ya User select hoga
        new RoleSelectScreen(stage, serviceName).show();
    }
}