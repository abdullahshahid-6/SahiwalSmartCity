package com.example.sahiwal.views;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;

// Login ke baad ye screen aati hai
// Role ke hisaab se Admin ya User dashboard dikhata hai
public class MainDashboard {

    private Stage stage;
    private String serviceName; // konsi service select ki thi
    private String role;        // Admin ya User

    // Center area — yahan modules dikhenge
    private BorderPane mainLayout;

    public MainDashboard(Stage stage, String serviceName, String role) {
        this.stage = stage;
        this.serviceName = serviceName;
        this.role = role;
    }

    public void show() {

        // ── Main Layout ──
        // BorderPane = Top, Left, Center, Right, Bottom areas
        mainLayout = new BorderPane();
        mainLayout.setStyle("-fx-background-color: #f5f5f5;");

        // Top bar
        mainLayout.setTop(createTopBar());

        // Sidebar — role ke hisaab se buttons
        mainLayout.setLeft(createSidebar());

        // Default center — dashboard home
        mainLayout.setCenter(createHomePanel());

        Scene scene = new Scene(mainLayout, 1050, 680);
        stage.setTitle("Sahiwal Smart City — " + role + " | " + serviceName);
        stage.setScene(scene);
        stage.show();
    }

    // ─────────────────────────────────────────
    // TOP BAR
    // ─────────────────────────────────────────
    private VBox createTopBar() {

        HBox topBar = new HBox();
        topBar.setPadding(new Insets(13, 25, 13, 25));
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setStyle("-fx-background-color: #145a32;");
        topBar.setSpacing(12);

        Label icon = new Label("🏛️");
        icon.setFont(Font.font(26));

        VBox titleBox = new VBox(2);
        Label title = new Label("SAHIWAL SMART CITY MANAGEMENT SYSTEM");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        title.setTextFill(Color.WHITE);

        // Role badge top bar mein
        Label sub = new Label(
                "Government of Punjab  |  " + serviceName +
                        "  |  Logged in as: " + role
        );
        sub.setFont(Font.font("Arial", 11));
        sub.setTextFill(Color.web("#a9dfbf"));

        titleBox.getChildren().addAll(title, sub);

        // Logout button — right side
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button btnLogout = new Button("Logout ⇦");
        btnLogout.setStyle(
                "-fx-background-color: #c0392b;" +
                        "-fx-text-fill: white;" +
                        "-fx-background-radius: 6;" +
                        "-fx-cursor: hand;" +
                        "-fx-font-size: 12;"
        );
        // Logout = service select screen pe wapas
        btnLogout.setOnAction(e -> new ServiceSelectScreen(stage).show());

        topBar.getChildren().addAll(icon, titleBox, spacer, btnLogout);

        // Green accent line
        HBox accentLine = new HBox();
        accentLine.setPrefHeight(4);
        accentLine.setStyle("-fx-background-color: #27ae60;");

        VBox header = new VBox();
        header.getChildren().addAll(topBar, accentLine);
        return header;
    }

    // ─────────────────────────────────────────
    // SIDEBAR
    // ─────────────────────────────────────────
    private VBox createSidebar() {

        VBox sidebar = new VBox(5);
        sidebar.setPadding(new Insets(20, 8, 20, 8));
        sidebar.setStyle("-fx-background-color: #1e8449;");
        sidebar.setPrefWidth(205);

        // Role label sidebar mein
        Label roleLabel = new Label(
                role.equals("Admin") ? "👨‍💼  ADMIN PANEL" : "👤  USER PANEL"
        );
        roleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 11));
        roleLabel.setTextFill(Color.web("#a9dfbf"));
        roleLabel.setPadding(new Insets(0, 0, 12, 8));

        sidebar.getChildren().add(roleLabel);

        // ── Admin buttons — full access ──
        if (role.equals("Admin")) {
            sidebar.getChildren().addAll(
                    makeSideBtn("🏠", "Dashboard",    e -> mainLayout.setCenter(createHomePanel())),
                    makeSideBtn("🚌", "Bus Routes",   e -> mainLayout.setCenter(new BusRoutesView().getView())),
                    makeSideBtn("🛣️", "Road Projects", e -> mainLayout.setCenter(new RoadProjectsView().getView())),
                    makeSideBtn("💡", "Street Lights", e -> mainLayout.setCenter(new StreetLightsView().getView())),
                    makeSideBtn("🗑️", "Waste", e -> mainLayout.setCenter(new WasteCollectionView().getView())),
                    makeSideBtn("🏗️", "Properties", e -> mainLayout.setCenter(new PublicPropertyView().getView()))
            );
        }

        // ── User buttons — limited access ──
        else {
            sidebar.getChildren().addAll(
                    makeSideBtn("🏠", "Home",            e -> mainLayout.setCenter(createHomePanel())),
                    makeSideBtn("🚌", "View Bus Info",   e -> mainLayout.setCenter(createComingSoon("🚌", "Bus Info"))),
                    makeSideBtn("📋", "Submit Complaint", e -> mainLayout.setCenter(createComingSoon("📋", "Submit Complaint")))
            );
        }

        // Version bottom mein
        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);
        Label version = new Label("v1.0 — BSCS Project 2026");
        version.setFont(Font.font("Arial", 9));
        version.setTextFill(Color.web("#a9dfbf"));
        version.setPadding(new Insets(0, 0, 0, 8));

        sidebar.getChildren().addAll(spacer, version);
        return sidebar;
    }

    // Sidebar button helper
    private Button makeSideBtn(String icon, String text,
                               javafx.event.EventHandler<javafx.event.ActionEvent> action) {
        Button btn = new Button(icon + "   " + text);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setPadding(new Insets(11, 15, 11, 12));
        btn.setFont(Font.font("Arial", 13));
        btn.setStyle(
                "-fx-background-color: transparent;" +
                        "-fx-text-fill: white;" +
                        "-fx-cursor: hand;" +
                        "-fx-background-radius: 6;"
        );
        btn.setOnMouseEntered(e -> btn.setStyle(
                "-fx-background-color: #145a32;" +
                        "-fx-text-fill: white;" +
                        "-fx-cursor: hand;" +
                        "-fx-background-radius: 6;"
        ));
        btn.setOnMouseExited(e -> btn.setStyle(
                "-fx-background-color: transparent;" +
                        "-fx-text-fill: white;" +
                        "-fx-cursor: hand;" +
                        "-fx-background-radius: 6;"
        ));
        btn.setOnAction(action);
        return btn;
    }

    // ─────────────────────────────────────────
    // HOME PANEL — Dashboard
    // ─────────────────────────────────────────
    private VBox createHomePanel() {

        VBox box = new VBox(20);
        box.setPadding(new Insets(25));
        box.setStyle("-fx-background-color: #f5f5f5;");

        // Title
        Label title = new Label(
                role.equals("Admin") ? "📊  Admin Dashboard" : "📋  User Dashboard"
        );
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        title.setTextFill(Color.web("#145a32"));

        HBox underline = new HBox();
        underline.setPrefHeight(3);
        underline.setMaxWidth(250);
        underline.setStyle("-fx-background-color: #27ae60;");

        // Welcome card
        VBox card = new VBox(10);
        card.setPadding(new Insets(20));
        card.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-color: #d5e8d4;" +
                        "-fx-border-radius: 8;" +
                        "-fx-border-width: 1;"
        );

        Label welcome = new Label(
                role.equals("Admin")
                        ? "👨‍💼  Welcome Admin! You have full access to manage all city services."
                        : "👤  Welcome! You can view city services and submit complaints."
        );
        welcome.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        welcome.setTextFill(Color.web("#145a32"));

        HBox divider = new HBox();
        divider.setPrefHeight(1);
        divider.setStyle("-fx-background-color: #d5e8d4;");

        // Role ke hisaab se info
        Label info = new Label(
                role.equals("Admin")
                        ?
                        "✅  Manage Bus Routes — Add, edit, delete buses and routes\n" +
                        "✅  Road Projects — Track construction progress and contractors\n" +
                        "✅  Street Lights — Resolve complaints and assign technicians\n" +
                        "✅  Waste Collection — Schedule and monitor collection areas\n" +
                        "✅  Public Property — Manage parks, schools and public buildings"
                        :
                        "🚌  View Bus Routes — Check timings and available buses\n" +
                        "📋  Submit Complaint — Report street light or waste issues\n\n" +
                        "⚠️  Note: To make changes, please contact the Admin."
        );
        info.setFont(Font.font("Arial", 13));
        info.setTextFill(Color.web("#444"));
        info.setLineSpacing(4);

        card.getChildren().addAll(welcome, divider, info);
        box.getChildren().addAll(title, underline, card);
        return box;
    }

    // ─────────────────────────────────────────
    // COMING SOON — Baaki modules placeholder
    // ─────────────────────────────────────────
    private VBox createComingSoon(String icon, String name) {

        VBox box = new VBox(12);
        box.setAlignment(Pos.CENTER);
        box.setStyle("-fx-background-color: #f5f5f5;");

        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font(55));

        Label label = new Label(name + " Module");
        label.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        label.setTextFill(Color.web("#145a32"));

        HBox line = new HBox();
        line.setPrefHeight(3);
        line.setMaxWidth(200);
        line.setStyle("-fx-background-color: #27ae60;");
        line.setAlignment(Pos.CENTER);

        Label sub = new Label("Coming soon — next step mein aayega!");
        sub.setFont(Font.font("Arial", 13));
        sub.setTextFill(Color.web("#888"));

        box.getChildren().addAll(iconLabel, label, line, sub);
        return box;
    }
}