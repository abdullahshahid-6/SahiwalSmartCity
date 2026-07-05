package com.example.sahiwal.views;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;

// Ye teesri screen hai — login karo
public class LoginScreen {

    private Stage stage;
    private String serviceName; // konsi service
    private String role;        // Admin ya User

    // Hardcoded credentials — DB ki zarurat nahi!
    private static final String ADMIN_USER = "admin";
    private static final String ADMIN_PASS = "admin123";
    private static final String USER_USER  = "user";
    private static final String USER_PASS  = "user123";

    public LoginScreen(Stage stage, String serviceName, String role) {
        this.stage = stage;
        this.serviceName = serviceName;
        this.role = role;
    }

    public void show() {

        VBox mainBox = new VBox(20);
        mainBox.setAlignment(Pos.CENTER);
        mainBox.setPadding(new Insets(40));
        mainBox.setStyle("-fx-background-color: #f5f5f5;");

        // ── Header ──
        Label icon = new Label(role.equals("Admin") ? "👨‍💼" : "👤");
        icon.setFont(Font.font(45));

        Label title = new Label("SAHIWAL SMART CITY");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        title.setTextFill(Color.web("#145a32"));

        // Service + Role info
        HBox infoBox = new HBox(10);
        infoBox.setAlignment(Pos.CENTER);

        Label svcBadge = makeBadge("📍 " + serviceName, "#e8f5e9", "#27ae60");
        Label roleBadge = makeBadge(
                role.equals("Admin") ? "👨‍💼 Admin" : "👤 User",
                role.equals("Admin") ? "#fdf3e3" : "#eaf4fb",
                role.equals("Admin") ? "#d68910" : "#2e86c1"
        );
        infoBox.getChildren().addAll(svcBadge, roleBadge);

        // ── Login Form Card ──
        VBox card = new VBox(15);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(30));
        card.setMaxWidth(380);
        card.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 12;" +
                        "-fx-border-color: #d5e8d4;" +
                        "-fx-border-radius: 12;" +
                        "-fx-border-width: 1;"
        );

        Label loginTitle = new Label("🔐  Login");
        loginTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        loginTitle.setTextFill(Color.web("#145a32"));

        // Username field
        Label lblUser = new Label("Username:");
        lblUser.setFont(Font.font("Arial", 13));
        lblUser.setTextFill(Color.web("#444"));

        TextField tfUser = new TextField();
        tfUser.setPromptText("Enter username");
        tfUser.setPadding(new Insets(10));
        tfUser.setMaxWidth(300);
        tfUser.setStyle(
                "-fx-border-color: #d5e8d4;" +
                        "-fx-border-radius: 6;" +
                        "-fx-background-radius: 6;"
        );

        // Password field
        Label lblPass = new Label("Password:");
        lblPass.setFont(Font.font("Arial", 13));
        lblPass.setTextFill(Color.web("#444"));

        PasswordField pfPass = new PasswordField();
        pfPass.setPromptText("Enter password");
        pfPass.setPadding(new Insets(10));
        pfPass.setMaxWidth(300);
        pfPass.setStyle(
                "-fx-border-color: #d5e8d4;" +
                        "-fx-border-radius: 6;" +
                        "-fx-background-radius: 6;"
        );

        // Error label — galat password pe dikhega
        Label lblError = new Label("");
        lblError.setTextFill(Color.RED);
        lblError.setFont(Font.font("Arial", 12));

        // Login button
        Button btnLogin = new Button("Login →");
        btnLogin.setPrefWidth(300);
        btnLogin.setPadding(new Insets(11));
        btnLogin.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        btnLogin.setTextFill(Color.WHITE);
        btnLogin.setStyle(
                "-fx-background-color: #145a32;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;"
        );

        // Login button action
        btnLogin.setOnAction(e -> {
            String username = tfUser.getText().trim();
            String password = pfPass.getText().trim();

            // Check karo — Admin hai ya User
            boolean isAdmin = username.equals(ADMIN_USER) && password.equals(ADMIN_PASS);
            boolean isUser  = username.equals(USER_USER)  && password.equals(USER_PASS);

            if (role.equals("Admin") && isAdmin) {
                // Admin login — main dashboard kholo
                new MainDashboard(stage, serviceName, "Admin").show();

            } else if (role.equals("User") && isUser) {
                // User login — user dashboard kholo
                new MainDashboard(stage, serviceName, "User").show();

            } else {
                // Galat credentials
                lblError.setText("❌ Wrong username or password!");
            }
        });

        card.getChildren().addAll(
                loginTitle, lblUser, tfUser,
                lblPass, pfPass, lblError, btnLogin);

        // Back button
        Button btnBack = new Button("← Back");
        btnBack.setStyle(
                "-fx-background-color: transparent;" +
                        "-fx-text-fill: #145a32;" +
                        "-fx-font-size: 13;" +
                        "-fx-cursor: hand;"
        );
        btnBack.setOnAction(e ->
                new RoleSelectScreen(stage, serviceName).show());

        mainBox.getChildren().addAll(
                icon, title, infoBox, card, btnBack);

        Scene scene = new Scene(mainBox, 800, 600);
        stage.setTitle("Sahiwal Smart City — Login");
        stage.setScene(scene);
        stage.show();
    }

    // Badge helper — chhota colored label
    private Label makeBadge(String text, String bg, String border) {
        Label lbl = new Label(text);
        lbl.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        lbl.setTextFill(Color.web(border));
        lbl.setPadding(new Insets(5, 12, 5, 12));
        lbl.setStyle(
                "-fx-background-color: " + bg + ";" +
                        "-fx-background-radius: 20;" +
                        "-fx-border-color: " + border + ";" +
                        "-fx-border-radius: 20;"
        );
        return lbl;
    }
}