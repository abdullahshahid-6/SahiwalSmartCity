package com.example.sahiwal.views;

import com.example.sahiwal.models.RoadProject;
import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import java.util.ArrayList;

public class RoadProjectsView {

    // Saare road projects yahan store honge
    private ArrayList<RoadProject> projectList = new ArrayList<>();

    // Table reference — baad mein refresh karne ke liye
    private TableView<RoadProject> table;

    // Form fields
    private TextField tfName;
    private TextField tfLocation;
    private TextField tfContractor;
    private TextField tfBudget;
    private TextField tfStart;
    private TextField tfDeadline;
    private TextField tfProgress;

    // ─── Poori screen return karo ───
    public VBox getView() {

        VBox mainBox = new VBox(20);
        mainBox.setPadding(new Insets(25));
        mainBox.setStyle("-fx-background-color: #f5f5f5;");

        // Title
        Label title = new Label("🛣️  Road Projects Management");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        title.setTextFill(Color.web("#145a32"));

        HBox underline = new HBox();
        underline.setPrefHeight(3);
        underline.setMaxWidth(300);
        underline.setStyle("-fx-background-color: #27ae60;");

        // Form + Table
        VBox formCard  = createFormCard();
        VBox tableCard = createTableCard();

        mainBox.getChildren().addAll(title, underline, formCard, tableCard);
        return mainBox;
    }

    // ─────────────────────────────────────────
    // FORM CARD
    // ─────────────────────────────────────────
    private VBox createFormCard() {

        VBox card = new VBox(15);
        card.setPadding(new Insets(20));
        card.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-color: #d5e8d4;" +
                        "-fx-border-radius: 8;" +
                        "-fx-border-width: 1;"
        );

        Label formTitle = new Label("➕  Add New Road Project");
        formTitle.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        formTitle.setTextFill(Color.web("#145a32"));

        // Row 1 — naam, location, contractor
        HBox row1 = new HBox(15);
        tfName       = createField("Project Name (e.g. Main Bazaar Road)");
        tfLocation   = createField("Location (e.g. Sahiwal City Center)");
        tfContractor = createField("Contractor Name");
        HBox.setHgrow(tfName, Priority.ALWAYS);
        HBox.setHgrow(tfLocation, Priority.ALWAYS);
        HBox.setHgrow(tfContractor, Priority.ALWAYS);
        row1.getChildren().addAll(tfName, tfLocation, tfContractor);

        // Row 2 — budget, start, deadline, progress
        HBox row2 = new HBox(15);
        tfBudget   = createField("Budget (Lakhs e.g. 50)");
        tfStart    = createField("Start Date (e.g. 01-01-2026)");
        tfDeadline = createField("Deadline (e.g. 01-06-2026)");
        tfProgress = createField("Progress % (0-100)");
        HBox.setHgrow(tfBudget,   Priority.ALWAYS);
        HBox.setHgrow(tfStart,    Priority.ALWAYS);
        HBox.setHgrow(tfDeadline, Priority.ALWAYS);
        HBox.setHgrow(tfProgress, Priority.ALWAYS);
        row2.getChildren().addAll(tfBudget, tfStart, tfDeadline, tfProgress);

        // Buttons
        HBox btnRow = new HBox(10);
        Button btnAdd      = makeBtn("✅  Add Project",     "#145a32", "#1e8449");
        Button btnDelete   = makeBtn("🗑️  Delete Selected", "#c0392b", "#e74c3c");
        Button btnComplete = makeBtn("✔  Mark Completed",  "#1a5276", "#2980b9");
        Button btnDelay    = makeBtn("⚠️  Mark Delayed",    "#b7950b", "#d4ac0d");
        Button btnClear    = makeBtn("✖  Clear",           "#555",    "#777");

        // ── Actions ──

        // Project add karo
        btnAdd.setOnAction(e -> addProject());

        // Project delete karo
        btnDelete.setOnAction(e -> deleteProject());

        // Status = Completed
        btnComplete.setOnAction(e -> {
            RoadProject sel = table.getSelectionModel().getSelectedItem();
            if (sel == null) { showAlert("Pehle project select karo!"); return; }
            sel.setProgress(100);
            sel.setStatus("Completed");
            refreshTable();
        });

        // Status = Delayed — agar kaam ruk gaya
        btnDelay.setOnAction(e -> {
            RoadProject sel = table.getSelectionModel().getSelectedItem();
            if (sel == null) { showAlert("Pehle project select karo!"); return; }
            sel.setStatus("Delayed 🔴");
            refreshTable();
        });

        btnClear.setOnAction(e -> clearForm());

        btnRow.getChildren().addAll(btnAdd, btnDelete, btnComplete, btnDelay, btnClear);
        card.getChildren().addAll(formTitle, row1, row2, btnRow);
        return card;
    }

    // ─────────────────────────────────────────
    // TABLE CARD
    // ─────────────────────────────────────────
    private VBox createTableCard() {

        VBox card = new VBox(10);
        card.setPadding(new Insets(20));
        card.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-color: #d5e8d4;" +
                        "-fx-border-radius: 8;" +
                        "-fx-border-width: 1;"
        );

        Label tableTitle = new Label("📋  Road Projects List");
        tableTitle.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        tableTitle.setTextFill(Color.web("#145a32"));

        table = new TableView<>();
        table.setPrefHeight(230);

        // ── Columns — SimpleStringProperty directly use kar rahe hain ──

        TableColumn<RoadProject, String> colName = new TableColumn<>("Project Name");
        colName.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getProjectName()));
        colName.setPrefWidth(160);

        TableColumn<RoadProject, String> colLoc = new TableColumn<>("Location");
        colLoc.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getLocation()));
        colLoc.setPrefWidth(140);

        TableColumn<RoadProject, String> colContractor = new TableColumn<>("Contractor");
        colContractor.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getContractor()));
        colContractor.setPrefWidth(130);

        TableColumn<RoadProject, String> colBudget = new TableColumn<>("Budget (Lakh)");
        colBudget.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(
                        String.valueOf(d.getValue().getBudgetLakh())));
        colBudget.setPrefWidth(100);

        TableColumn<RoadProject, String> colStart = new TableColumn<>("Start Date");
        colStart.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getStartDate()));
        colStart.setPrefWidth(100);

        TableColumn<RoadProject, String> colDeadline = new TableColumn<>("Deadline");
        colDeadline.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getDeadline()));
        colDeadline.setPrefWidth(100);

        TableColumn<RoadProject, String> colProgress = new TableColumn<>("Progress %");
        colProgress.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(
                        d.getValue().getProgress() + "%"));
        colProgress.setPrefWidth(90);

        TableColumn<RoadProject, String> colStatus = new TableColumn<>("Status");
        colStatus.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getStatus()));
        colStatus.setPrefWidth(120);

        table.getColumns().addAll(
                colName, colLoc, colContractor, colBudget,
                colStart, colDeadline, colProgress, colStatus);

        card.getChildren().addAll(tableTitle, table);
        return card;
    }

    // ─────────────────────────────────────────
    // ACTIONS
    // ─────────────────────────────────────────

    private void addProject() {

        // Validation — khali fields check karo
        if (tfName.getText().isEmpty() || tfLocation.getText().isEmpty() ||
                tfContractor.getText().isEmpty() || tfBudget.getText().isEmpty() ||
                tfStart.getText().isEmpty() || tfDeadline.getText().isEmpty()) {
            showAlert("Sab fields fill karo!");
            return;
        }

        // Budget number check
        double budget;
        try {
            budget = Double.parseDouble(tfBudget.getText().trim());
        } catch (NumberFormatException e) {
            showAlert("Budget number hona chahiye!");
            return;
        }

        // Progress check
        int progress = 0;
        if (!tfProgress.getText().isEmpty()) {
            try {
                progress = Integer.parseInt(tfProgress.getText().trim());
                if (progress < 0 || progress > 100) {
                    showAlert("Progress 0 se 100 ke beech hona chahiye!");
                    return;
                }
            } catch (NumberFormatException e) {
                showAlert("Progress number hona chahiye!");
                return;
            }
        }

        // Nayi project object banao (OOP)
        RoadProject proj = new RoadProject(
                tfName.getText().trim(),
                tfLocation.getText().trim(),
                tfContractor.getText().trim(),
                budget,
                tfStart.getText().trim(),
                tfDeadline.getText().trim()
        );
        proj.setProgress(progress);

        projectList.add(proj);
        refreshTable();
        clearForm();
    }

    private void deleteProject() {
        RoadProject sel = table.getSelectionModel().getSelectedItem();
        if (sel == null) { showAlert("Pehle project select karo!"); return; }
        projectList.remove(sel);
        refreshTable();
    }

    private void clearForm() {
        tfName.clear(); tfLocation.clear(); tfContractor.clear();
        tfBudget.clear(); tfStart.clear(); tfDeadline.clear(); tfProgress.clear();
    }

    private void refreshTable() {
        table.getItems().clear();
        table.getItems().addAll(projectList);
    }

    // ─────────────────────────────────────────
    // HELPERS
    // ─────────────────────────────────────────

    // TextField helper
    private TextField createField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setPadding(new Insets(8));
        tf.setStyle(
                "-fx-border-color: #d5e8d4;" +
                        "-fx-border-radius: 5;" +
                        "-fx-background-radius: 5;"
        );
        return tf;
    }

    // Button helper
    private Button makeBtn(String text, String color, String hover) {
        Button btn = new Button(text);
        btn.setPadding(new Insets(9, 16, 9, 16));
        btn.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        btn.setTextFill(Color.WHITE);
        btn.setStyle("-fx-background-color:" + color + ";-fx-background-radius:6;-fx-cursor:hand;");
        btn.setOnMouseEntered(e -> btn.setStyle(
                "-fx-background-color:" + hover + ";-fx-background-radius:6;-fx-cursor:hand;"));
        btn.setOnMouseExited(e -> btn.setStyle(
                "-fx-background-color:" + color + ";-fx-background-radius:6;-fx-cursor:hand;"));
        return btn;
    }

    // Column helper — har column ke liye alag alag likhne ki zarurat nahi
    private TableColumn<RoadProject, String> col(String title, int width,
                                                 javafx.util.Callback<TableColumn.CellDataFeatures<RoadProject, String>,
                                                         javafx.beans.value.ObservableValue<String>> factory) {
        TableColumn<RoadProject, String> c = new TableColumn<>(title);
        c.setCellValueFactory(factory);
        c.setPrefWidth(width);
        return c;
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Warning");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}