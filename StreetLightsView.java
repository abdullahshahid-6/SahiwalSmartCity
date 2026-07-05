package com.example.sahiwal.views;

import com.example.sahiwal.models.StreetLight;
import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import java.util.ArrayList;

public class StreetLightsView {

    // Saari complaints yahan store hongi
    private ArrayList<StreetLight> lightList = new ArrayList<>();

    // Table reference
    private TableView<StreetLight> table;

    // Form fields
    private TextField tfPole;
    private TextField tfArea;
    private TextField tfLocation;
    private TextField tfComplaint;
    private TextField tfDate;
    private TextField tfTechnician;

    // ─── Poori screen return karo ───
    public VBox getView() {

        VBox mainBox = new VBox(20);
        mainBox.setPadding(new Insets(25));
        mainBox.setStyle("-fx-background-color: #f5f5f5;");

        // Title
        Label title = new Label("💡  Street Light Maintenance");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        title.setTextFill(Color.web("#145a32"));

        HBox underline = new HBox();
        underline.setPrefHeight(3);
        underline.setMaxWidth(300);
        underline.setStyle("-fx-background-color: #27ae60;");

        // Stats row — pending, in progress, fixed count
        HBox statsRow = createStatsRow();

        VBox formCard  = createFormCard();
        VBox tableCard = createTableCard();

        mainBox.getChildren().addAll(title, underline, statsRow, formCard, tableCard);
        return mainBox;
    }

    // ─────────────────────────────────────────
    // STATS ROW — Pending / In Progress / Fixed
    // ─────────────────────────────────────────
    private HBox createStatsRow() {
        HBox row = new HBox(15);

        // Ye cards stats dikhayenge
        // Abhi 0 hain — data add hone pe refreshStats() call hoga
        VBox pending    = makeStatCard("🔴 Pending",     "0", "#c0392b");
        VBox inProgress = makeStatCard("🟡 In Progress", "0", "#b7950b");
        VBox fixed      = makeStatCard("🟢 Fixed",       "0", "#145a32");

        row.getChildren().addAll(pending, inProgress, fixed);
        return row;
    }

    // Stat card helper
    private VBox makeStatCard(String label, String count, String color) {
        VBox card = new VBox(5);
        card.setPadding(new Insets(12, 20, 12, 20));
        card.setAlignment(Pos.CENTER);
        card.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-color: #d5e8d4;" +
                        "-fx-border-radius: 8;" +
                        "-fx-border-width: 1;"
        );

        Label countLabel = new Label(count);
        countLabel.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        countLabel.setTextFill(Color.web(color));

        Label nameLabel = new Label(label);
        nameLabel.setFont(Font.font("Arial", 12));
        nameLabel.setTextFill(Color.web("#666"));

        card.getChildren().addAll(countLabel, nameLabel);
        return card;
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

        Label formTitle = new Label("➕  Register New Complaint");
        formTitle.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        formTitle.setTextFill(Color.web("#145a32"));

        // Row 1
        HBox row1 = new HBox(15);
        tfPole      = createField("Pole Number (e.g. P-101)");
        tfArea      = createField("Area (e.g. Model Town)");
        tfLocation  = createField("Location (e.g. Near Masjid)");
        tfDate      = createField("Report Date (e.g. 10-05-2026)");
        HBox.setHgrow(tfPole,     Priority.ALWAYS);
        HBox.setHgrow(tfArea,     Priority.ALWAYS);
        HBox.setHgrow(tfLocation, Priority.ALWAYS);
        HBox.setHgrow(tfDate,     Priority.ALWAYS);
        row1.getChildren().addAll(tfPole, tfArea, tfLocation, tfDate);

        // Row 2
        HBox row2 = new HBox(15);
        tfComplaint  = createField("Complaint (e.g. Light not working)");
        tfTechnician = createField("Assign Technician (e.g. Ali Khan)");
        HBox.setHgrow(tfComplaint,  Priority.ALWAYS);
        HBox.setHgrow(tfTechnician, Priority.ALWAYS);
        row2.getChildren().addAll(tfComplaint, tfTechnician);

        // Buttons
        HBox btnRow = new HBox(10);
        Button btnAdd      = makeBtn("✅  Add Complaint",    "#145a32", "#1e8449");
        Button btnDelete   = makeBtn("🗑️  Delete",          "#c0392b", "#e74c3c");
        Button btnProgress = makeBtn("🟡  In Progress",     "#b7950b", "#d4ac0d");
        Button btnFixed    = makeBtn("🟢  Mark Fixed",      "#1a5276", "#2980b9");
        Button btnClear    = makeBtn("✖  Clear",           "#555",    "#777");

        // Add complaint
        btnAdd.setOnAction(e -> addComplaint());

        // Delete
        btnDelete.setOnAction(e -> {
            StreetLight sel = table.getSelectionModel().getSelectedItem();
            if (sel == null) { showAlert("Pehle complaint select karo!"); return; }
            lightList.remove(sel);
            refreshTable();
        });

        // Status = In Progress
        btnProgress.setOnAction(e -> {
            StreetLight sel = table.getSelectionModel().getSelectedItem();
            if (sel == null) { showAlert("Pehle complaint select karo!"); return; }
            sel.setStatus("In Progress 🟡");
            refreshTable();
        });

        // Status = Fixed
        btnFixed.setOnAction(e -> {
            StreetLight sel = table.getSelectionModel().getSelectedItem();
            if (sel == null) { showAlert("Pehle complaint select karo!"); return; }
            sel.setStatus("Fixed 🟢");
            refreshTable();
        });

        btnClear.setOnAction(e -> clearForm());

        btnRow.getChildren().addAll(btnAdd, btnDelete, btnProgress, btnFixed, btnClear);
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

        Label tableTitle = new Label("📋  Complaints List");
        tableTitle.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        tableTitle.setTextFill(Color.web("#145a32"));

        table = new TableView<>();
        table.setPrefHeight(220);

        // Columns
        TableColumn<StreetLight, String> colPole = new TableColumn<>("Pole No.");
        colPole.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getPoleNumber()));
        colPole.setPrefWidth(80);

        TableColumn<StreetLight, String> colArea = new TableColumn<>("Area");
        colArea.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getArea()));
        colArea.setPrefWidth(110);

        TableColumn<StreetLight, String> colLoc = new TableColumn<>("Location");
        colLoc.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getLocation()));
        colLoc.setPrefWidth(130);

        TableColumn<StreetLight, String> colComp = new TableColumn<>("Complaint");
        colComp.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getComplaint()));
        colComp.setPrefWidth(160);

        TableColumn<StreetLight, String> colTech = new TableColumn<>("Technician");
        colTech.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getTechnician()));
        colTech.setPrefWidth(120);

        TableColumn<StreetLight, String> colDate = new TableColumn<>("Date");
        colDate.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getReportDate()));
        colDate.setPrefWidth(100);

        TableColumn<StreetLight, String> colStatus = new TableColumn<>("Status");
        colStatus.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getStatus()));
        colStatus.setPrefWidth(120);

        table.getColumns().addAll(
                colPole, colArea, colLoc, colComp, colTech, colDate, colStatus);

        card.getChildren().addAll(tableTitle, table);
        return card;
    }

    // ─────────────────────────────────────────
    // ACTIONS
    // ─────────────────────────────────────────
    private void addComplaint() {

        if (tfPole.getText().isEmpty() || tfArea.getText().isEmpty() ||
                tfLocation.getText().isEmpty() || tfComplaint.getText().isEmpty() ||
                tfDate.getText().isEmpty()) {
            showAlert("Sab zaruri fields fill karo!");
            return;
        }

        // Nayi complaint object banao (OOP)
        StreetLight light = new StreetLight(
                tfPole.getText().trim(),
                tfArea.getText().trim(),
                tfLocation.getText().trim(),
                tfComplaint.getText().trim(),
                tfDate.getText().trim()
        );

        // Agar technician diya hai to assign karo
        if (!tfTechnician.getText().isEmpty()) {
            light.setTechnician(tfTechnician.getText().trim());
            light.setStatus("In Progress 🟡");
        }

        lightList.add(light);
        refreshTable();
        clearForm();
    }

    private void clearForm() {
        tfPole.clear(); tfArea.clear(); tfLocation.clear();
        tfComplaint.clear(); tfDate.clear(); tfTechnician.clear();
    }

    private void refreshTable() {
        table.getItems().clear();
        table.getItems().addAll(lightList);
    }

    // ─────────────────────────────────────────
    // HELPERS
    // ─────────────────────────────────────────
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

    private Button makeBtn(String text, String color, String hover) {
        Button btn = new Button(text);
        btn.setPadding(new Insets(9, 16, 9, 16));
        btn.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        btn.setTextFill(Color.WHITE);
        btn.setStyle(
                "-fx-background-color:" + color + ";" +
                        "-fx-background-radius:6;-fx-cursor:hand;");
        btn.setOnMouseEntered(e -> btn.setStyle(
                "-fx-background-color:" + hover + ";" +
                        "-fx-background-radius:6;-fx-cursor:hand;"));
        btn.setOnMouseExited(e -> btn.setStyle(
                "-fx-background-color:" + color + ";" +
                        "-fx-background-radius:6;-fx-cursor:hand;"));
        return btn;
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Warning");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}