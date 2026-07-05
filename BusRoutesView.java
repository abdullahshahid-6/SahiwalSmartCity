package com.example.sahiwal.views;

import com.example.sahiwal.models.Bus;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import java.util.ArrayList;

public class BusRoutesView {

    // ─── Ye list hai jisme saari buses store hongi ───
    private ArrayList<Bus> busList = new ArrayList<>();

    // ─── Table jisme buses dikhein gi ───
    private TableView<Bus> table;

    // ─── Input fields ───
    private TextField tfBusNumber;
    private TextField tfDriverName;
    private TextField tfCapacity;
    private TextField tfRoute;
    private TextField tfMorningTime;
    private TextField tfEveningTime;

    // ─── Ye method poori screen return karta hai ───
    public VBox getView() {

        // Main container — sab kuch iske andar hoga
        VBox mainBox = new VBox(20);
        mainBox.setPadding(new Insets(25));
        mainBox.setStyle("-fx-background-color: #f5f5f5;");

        // ── Page Title ──
        Label title = new Label("🚌  Bus Routes Management");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        title.setTextFill(Color.web("#145a32"));

        // Green underline
        HBox underline = new HBox();
        underline.setPrefHeight(3);
        underline.setMaxWidth(280);
        underline.setStyle("-fx-background-color: #27ae60;");

        // ── Form Card (Bus add karne ka form) ──
        VBox formCard = createFormCard();

        // ── Table Card (Buses dikhane ki table) ──
        VBox tableCard = createTableCard();

        // Sab main box mein daalo
        mainBox.getChildren().addAll(title, underline, formCard, tableCard);

        return mainBox;
    }

    // ─────────────────────────────────────────
    // FORM — Nayi Bus Add Karne Ka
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

        // Form title
        Label formTitle = new Label("➕  Add New Bus");
        formTitle.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        formTitle.setTextFill(Color.web("#145a32"));

        // ── Row 1: Bus Number, Driver Name, Capacity ──
        HBox row1 = new HBox(15);

        tfBusNumber  = createField("Bus Number (e.g. SWL-01)");
        tfDriverName = createField("Driver Name");
        tfCapacity   = createField("Capacity (e.g. 40)");

        // Har field ko equal space do
        HBox.setHgrow(tfBusNumber,  Priority.ALWAYS);
        HBox.setHgrow(tfDriverName, Priority.ALWAYS);
        HBox.setHgrow(tfCapacity,   Priority.ALWAYS);

        row1.getChildren().addAll(tfBusNumber, tfDriverName, tfCapacity);

        // ── Row 2: Route, Morning Time, Evening Time ──
        HBox row2 = new HBox(15);

        tfRoute       = createField("Route (e.g. Sahiwal → Lahore)");
        tfMorningTime = createField("Morning Time (e.g. 07:00 AM)");
        tfEveningTime = createField("Evening Time (e.g. 05:00 PM)");

        HBox.setHgrow(tfRoute,       Priority.ALWAYS);
        HBox.setHgrow(tfMorningTime, Priority.ALWAYS);
        HBox.setHgrow(tfEveningTime, Priority.ALWAYS);

        row2.getChildren().addAll(tfRoute, tfMorningTime, tfEveningTime);

        // ── Buttons Row ──
        HBox btnRow = new HBox(10);
        btnRow.setAlignment(Pos.CENTER_LEFT);

        Button btnAdd    = createButton("✅  Add Bus",       "#145a32", "#1e8449");
        Button btnDelete = createButton("🗑️  Delete Selected", "#c0392b", "#e74c3c");
        Button btnToggle = createButton("🔄  Toggle Status",  "#b7950b", "#d4ac0d");
        Button btnClear  = createButton("✖  Clear Form",     "#555",    "#777");

        // ── Button Actions ──

        // Add button — bus banao aur list mein daalo
        btnAdd.setOnAction(e -> addBus());

        // Delete button — selected bus hatao
        btnDelete.setOnAction(e -> deleteBus());

        // Toggle button — Active ↔ Out of Service
        btnToggle.setOnAction(e -> toggleStatus());

        // Clear button — form saaf karo
        btnClear.setOnAction(e -> clearForm());

        btnRow.getChildren().addAll(btnAdd, btnDelete, btnToggle, btnClear);

        // Sab card mein daalo
        card.getChildren().addAll(formTitle, row1, row2, btnRow);
        return card;
    }

    // ─────────────────────────────────────────
    // TABLE — Buses Dikhane Ki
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

        Label tableTitle = new Label("📋  Registered Buses");
        tableTitle.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        tableTitle.setTextFill(Color.web("#145a32"));

        // Table banao
        table = new TableView<>();
        table.setPrefHeight(250);
        table.setStyle("-fx-border-color: #d5e8d4;");

        // ── Columns ──
        TableColumn<Bus, String> colNumber  = new TableColumn<>("Bus Number");
        TableColumn<Bus, String> colDriver  = new TableColumn<>("Driver");
        TableColumn<Bus, String> colCap     = new TableColumn<>("Capacity");
        TableColumn<Bus, String> colRoute   = new TableColumn<>("Route");
        TableColumn<Bus, String> colMorning = new TableColumn<>("Morning");
        TableColumn<Bus, String> colEvening = new TableColumn<>("Evening");
        TableColumn<Bus, String> colStatus  = new TableColumn<>("Status");

        // Har column ko data kahan se milega
        colNumber.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getBusNumber()));
        colDriver.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getDriverName()));
        colCap.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(String.valueOf(d.getValue().getCapacity())));
        colRoute.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getRoute()));
        colMorning.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getMorningTime()));
        colEvening.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getEveningTime()));
        colStatus.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getStatus()));

        // Column widths
        colNumber.setPrefWidth(100);
        colDriver.setPrefWidth(130);
        colCap.setPrefWidth(80);
        colRoute.setPrefWidth(200);
        colMorning.setPrefWidth(110);
        colEvening.setPrefWidth(110);
        colStatus.setPrefWidth(120);

        // Columns table mein daalo
        table.getColumns().addAll(
                colNumber, colDriver, colCap,
                colRoute, colMorning, colEvening, colStatus
        );

        card.getChildren().addAll(tableTitle, table);
        return card;
    }

    // ─────────────────────────────────────────
    // ACTIONS
    // ─────────────────────────────────────────

    // Bus add karo
    private void addBus() {

        // Check karo koi field khali to nahi
        if (tfBusNumber.getText().isEmpty() ||
                tfDriverName.getText().isEmpty() ||
                tfCapacity.getText().isEmpty() ||
                tfRoute.getText().isEmpty()) {

            showAlert("Please fill all required fields!");
            return;
        }

        // Capacity number hai ya nahi check karo
        int capacity;
        try {
            capacity = Integer.parseInt(tfCapacity.getText().trim());
        } catch (NumberFormatException e) {
            showAlert("Capacity must be a number!");
            return;
        }

        // Nayi bus banao (OOP — Bus class use ho rahi hai)
        Bus newBus = new Bus(
                tfBusNumber.getText().trim(),
                tfDriverName.getText().trim(),
                capacity,
                tfRoute.getText().trim(),
                tfMorningTime.getText().trim(),
                tfEveningTime.getText().trim()
        );

        // ArrayList mein daalo
        busList.add(newBus);

        // Table update karo
        refreshTable();

        // Form clear karo
        clearForm();
    }

    // Bus delete karo
    private void deleteBus() {

        // Table se selected bus lo
        Bus selected = table.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Please select a bus to delete!");
            return;
        }

        // ArrayList se hatao
        busList.remove(selected);

        // Table update karo
        refreshTable();
    }

    // Status toggle karo — Active ↔ Out of Service
    private void toggleStatus() {

        Bus selected = table.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Please select a bus to toggle status!");
            return;
        }

        // Agar Active hai to Out of Service, warna Active
        if (selected.getStatus().equals("Active")) {
            selected.setStatus("Out of Service");
        } else {
            selected.setStatus("Active");
        }

        // Table refresh karo
        refreshTable();
    }

    // Form fields saaf karo
    private void clearForm() {
        tfBusNumber.clear();
        tfDriverName.clear();
        tfCapacity.clear();
        tfRoute.clear();
        tfMorningTime.clear();
        tfEveningTime.clear();
    }

    // Table ko fresh data se update karo
    private void refreshTable() {
        table.getItems().clear();
        table.getItems().addAll(busList);
    }

    // ─────────────────────────────────────────
    // HELPER METHODS
    // ─────────────────────────────────────────

    // TextField banane ka helper
    private TextField createField(String placeholder) {
        TextField tf = new TextField();
        tf.setPromptText(placeholder);
        tf.setPadding(new Insets(8));
        tf.setStyle(
                "-fx-border-color: #d5e8d4;" +
                        "-fx-border-radius: 5;" +
                        "-fx-background-radius: 5;"
        );
        return tf;
    }

    // Button banane ka helper
    private Button createButton(String text, String color, String hoverColor) {
        Button btn = new Button(text);
        btn.setPadding(new Insets(9, 18, 9, 18));
        btn.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        btn.setTextFill(Color.WHITE);
        btn.setStyle(
                "-fx-background-color: " + color + ";" +
                        "-fx-background-radius: 6;" +
                        "-fx-cursor: hand;"
        );
        btn.setOnMouseEntered(e -> btn.setStyle(
                "-fx-background-color: " + hoverColor + ";" +
                        "-fx-background-radius: 6;" +
                        "-fx-cursor: hand;"
        ));
        btn.setOnMouseExited(e -> btn.setStyle(
                "-fx-background-color: " + color + ";" +
                        "-fx-background-radius: 6;" +
                        "-fx-cursor: hand;"
        ));
        return btn;
    }

    // Alert popup dikhao
    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Warning");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}