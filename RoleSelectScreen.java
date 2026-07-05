package com.example.sahiwal.views;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;

// Ye doosri screen hai — Admin ya User select karo
public class RoleSelectScreen {

    private Stage stage;

    // serviceName = pichli screen se aya — konsi service select ki thi
    private String serviceName;

    public RoleSelectScreen(Stage stage, String serviceName) {
        this.stage = stage;
        this.serviceName = serviceName;
    }

    public void show() {

        VBox mainBox = new VBox(25);
        mainBox.setAlignment(Pos.CENTER);
        mainBox.setPadding(new Insets(40));
        mainBox.setStyle("-fx-background-color: #f5f5f5;");

        // ── Header ──
        Label icon = new Label("🏙️");
        icon.setFont(Font.font(45));

        Label title = new Label("SAHIWAL SMART CITY");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        title.setTextFill(Color.web("#145a32"));

        // Konsi service select ki thi — dikhao
        Label serviceLabel = new Label("Service: " + serviceName);
        serviceLabel.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        serviceLabel.setTextFill(Color.web("#27ae60"));
        serviceLabel.setPadding(new Insets(5, 15, 5, 15));
        serviceLabel.setStyle(
                "-fx-background-color: #e8f5e9;" +
                        "-fx-background-radius: 20;" +
                        "-fx-border-color: #27ae60;" +
                        "-fx-border-radius: 20;"
        );

        Label selectLabel = new Label("Select Your Role:");
        selectLabel.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        selectLabel.setTextFill(Color.web("#333"));

        // ── Role Buttons ──
        HBox rolesBox = new HBox(20);
        rolesBox.setAlignment(Pos.CENTER);

        // Admin button
        Button btnAdmin = createRoleButton("👨‍💼", "Admin",
                "Full Access\nAdd, Edit, Delete, Manage");
        btnAdmin.setOnAction(e ->
                new LoginScreen(stage, serviceName, "Admin").show());

        // User button
        Button btnUser = createRoleButton("👤", "User",
                "Limited Access\nView & Submit Complaints");
        btnUser.setOnAction(e ->
                new LoginScreen(stage, serviceName, "User").show());

        rolesBox.getChildren().addAll(btnAdmin, btnUser);

        // ── Back Button ──
        Button btnBack = new Button("← Back");
        btnBack.setStyle(
                "-fx-background-color: transparent;" +
                        "-fx-text-fill: #145a32;" +
                        "-fx-font-size: 13;" +
                        "-fx-cursor: hand;"
        );
        // Pichli screen pe wapas jao
        btnBack.setOnAction(e -> new ServiceSelectScreen(stage).show());

        mainBox.getChildren().addAll(
                icon, title, serviceLabel, selectLabel, rolesBox, btnBack);

        Scene scene = new Scene(mainBox, 800, 550);
        stage.setTitle("Sahiwal Smart City — Select Role");
        stage.setScene(scene);
        stage.show();
    }

    // Role button helper
    private Button createRoleButton(String icon, String role, String desc) {

        VBox box = new VBox(8);
        box.setAlignment(Pos.CENTER);
        box.setPrefSize(180, 130);

        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font(38));

        Label roleLabel = new Label(role);
        roleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        roleLabel.setTextFill(Color.web("#145a32"));

        Label descLabel = new Label(desc);
        descLabel.setFont(Font.font("Arial", 11));
        descLabel.setTextFill(Color.web("#888"));
        descLabel.setTextAlignment(TextAlignment.CENTER);

        box.getChildren().addAll(iconLabel, roleLabel, descLabel);

        Button btn = new Button();
        btn.setGraphic(box);
        btn.setPrefSize(190, 140);
        btn.setStyle(
                "-fx-background-color: white;" +
                        "-fx-border-color: #d5e8d4;" +
                        "-fx-border-radius: 12;" +
                        "-fx-background-radius: 12;" +
                        "-fx-cursor: hand;"
        );

        btn.setOnMouseEntered(e -> btn.setStyle(
                "-fx-background-color: #e8f5e9;" +
                        "-fx-border-color: #27ae60;" +
                        "-fx-border-radius: 12;" +
                        "-fx-background-radius: 12;" +
                        "-fx-cursor: hand;" +
                        "-fx-border-width: 2;"
        ));
        btn.setOnMouseExited(e -> btn.setStyle(
                "-fx-background-color: white;" +
                        "-fx-border-color: #d5e8d4;" +
                        "-fx-border-radius: 12;" +
                        "-fx-background-radius: 12;" +
                        "-fx-cursor: hand;"
        ));

        return btn;
    }
}