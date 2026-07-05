package com.example.sahiwal.views;

import com.example.sahiwal.models.WasteArea;
import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import java.util.ArrayList;

public class WasteCollectionView {

    // Saare areas yahan store honge
    private ArrayList<WasteArea> areaList = new ArrayList<>();

    // Table reference
    private TableView<WasteArea> table;

    // Form fields
    private TextField tfArea;
    private TextField tfDriver;
    private TextField tfVehicle;
    private TextField tfSchedule;
    private TextField tfDate;

    // ─── Poori screen return karo ───
    public VBox getView() {

        VBox mainBox = new VBox(20);
        mainBox.setPadding(new Insets(25));
        mainBox.setStyle("-fx-background-color: #f5f5f5;");

        // Title
        Label title = new Label("🗑️  Waste Collection Manager");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        title.setTextFill(Color.web("#145a32"));

        HBox underline = new HBox();
        underline.setPrefHeight(3);
        underline.setMaxWidth(280);
        underline.setStyle("-fx-background-color: #27ae60;");

        // Stats
        HBox statsRow = createStatsRow();

        VBox formCard  = createFormCard();
        VBox tableCard = createTableCard();

        mainBox.getChildren().addAll(title, underline, statsRow, formCard, tableCard);
        return mainBox;
    }

    // ─────────────────────────────────────────
    // STATS ROW
    // ─────────────────────────────────────────
    private HBox createStatsRow() {
        HBox row = new HBox(15);

        VBox total   = makeStatCard("📍 Total Areas",  "0", "#145a32");
        VBox collected = makeStatCard("✅ Collected",  "0", "#1a5276");
        VBox missed  = makeStatCard("🔴 Missed",       "0", "#c0392b");
        VBox pending = makeStatCard("🟡 Pending",      "0", "#b7950b");

        row.getChildren().addAll(total, collected, missed, pending);
        return row;
    }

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

        Label formTitle = new Label("➕  Add New Area");
        formTitle.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        formTitle.setTextFill(Color.web("#145a32"));

        // Row 1
        HBox row1 = new HBox(15);
        tfArea    = createField("Area Name (e.g. Model Town)");
        tfDriver  = createField("Driver Name");
        tfVehicle = createField("Vehicle No. (e.g. SWL-001)");
        HBox.setHgrow(tfArea,    Priority.ALWAYS);
        HBox.setHgrow(tfDriver,  Priority.ALWAYS);
        HBox.setHgrow(tfVehicle, Priority.ALWAYS);
        row1.getChildren().addAll(tfArea, tfDriver, tfVehicle);

        // Row 2
        HBox row2 = new HBox(15);
        tfSchedule = createField("Schedule (e.g. Mon, Wed, Fri)");
        tfDate     = createField("Last Collection Date (e.g. 10-05-2026)");
        HBox.setHgrow(tfSchedule, Priority.ALWAYS);
        HBox.setHgrow(tfDate,     Priority.ALWAYS);
        row2.getChildren().addAll(tfSchedule, tfDate);

        // Buttons
        HBox btnRow = new HBox(10);
        Button btnAdd      = makeBtn("✅  Add Area",        "#145a32", "#1e8449");
        Button btnDelete   = makeBtn("🗑️  Delete",         "#c0392b", "#e74c3c");
        Button btnCollect  = makeBtn("✅  Mark Collected",  "#1a5276", "#2980b9");
        Button btnMissed   = makeBtn("🔴  Mark Missed",    "#c0392b", "#e74c3c");
        Button btnClear    = makeBtn("✖  Clear",          "#555",    "#777");

        // Add area
        btnAdd.setOnAction(e -> addArea());

        // Delete
        btnDelete.setOnAction(e -> {
            WasteArea sel = table.getSelectionModel().getSelectedItem();
            if (sel == null) { showAlert("Pehle area select karo!"); return; }
            areaList.remove(sel);
            refreshTable();
        });

        // Mark Collected
        btnCollect.setOnAction(e -> {
            WasteArea sel = table.getSelectionModel().getSelectedItem();
            if (sel == null) { showAlert("Pehle area select karo!"); return; }

            // Date field mein kuch hai to use karo, warna today
            String date = tfDate.getText().isEmpty()
                    ? "Today" : tfDate.getText().trim();

            sel.setStatus("Collected ✅");
            sel.setLastCollection(date);
            refreshTable();
        });

        // Mark Missed
        btnMissed.setOnAction(e -> {
            WasteArea sel = table.getSelectionModel().getSelectedItem();
            if (sel == null) { showAlert("Pehle area select karo!"); return; }
            sel.incrementMissed(); // missed count +1
            refreshTable();
        });

        btnClear.setOnAction(e -> clearForm());

        btnRow.getChildren().addAll(
                btnAdd, btnDelete, btnCollect, btnMissed, btnClear);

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

        Label tableTitle = new Label("📋  Areas List");
        tableTitle.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        tableTitle.setTextFill(Color.web("#145a32"));

        table = new TableView<>();
        table.setPrefHeight(220);

        // Columns
        TableColumn<WasteArea, String> colArea = new TableColumn<>("Area");
        colArea.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getAreaName()));
        colArea.setPrefWidth(130);

        TableColumn<WasteArea, String> colDriver = new TableColumn<>("Driver");
        colDriver.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getDriverName()));
        colDriver.setPrefWidth(120);

        TableColumn<WasteArea, String> colVehicle = new TableColumn<>("Vehicle No.");
        colVehicle.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getVehicleNumber()));
        colVehicle.setPrefWidth(110);

        TableColumn<WasteArea, String> colSchedule = new TableColumn<>("Schedule");
        colSchedule.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getSchedule()));
        colSchedule.setPrefWidth(140);

        TableColumn<WasteArea, String> colLast = new TableColumn<>("Last Collection");
        colLast.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getLastCollection()));
        colLast.setPrefWidth(120);

        TableColumn<WasteArea, String> colMissed = new TableColumn<>("Missed");
        colMissed.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(
                        String.valueOf(d.getValue().getMissedCount())));
        colMissed.setPrefWidth(70);

        TableColumn<WasteArea, String> colStatus = new TableColumn<>("Status");
        colStatus.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getStatus()));
        colStatus.setPrefWidth(120);

        table.getColumns().addAll(
                colArea, colDriver, colVehicle,
                colSchedule, colLast, colMissed, colStatus);

        card.getChildren().addAll(tableTitle, table);
        return card;
    }

    // ─────────────────────────────────────────
    // ACTIONS
    // ─────────────────────────────────────────
    private void addArea() {

        if (tfArea.getText().isEmpty() || tfDriver.getText().isEmpty() ||
                tfVehicle.getText().isEmpty() || tfSchedule.getText().isEmpty()) {
            showAlert("Sab zaruri fields fill karo!");
            return;
        }

        // Nayi area object banao (OOP)
        WasteArea area = new WasteArea(
                tfArea.getText().trim(),
                tfDriver.getText().trim(),
                tfVehicle.getText().trim(),
                tfSchedule.getText().trim()
        );

        // Agar date di hai to set karo
        if (!tfDate.getText().isEmpty()) {
            area.setLastCollection(tfDate.getText().trim());
        }

        areaList.add(area);
        refreshTable();
        clearForm();
    }

    private void clearForm() {
        tfArea.clear(); tfDriver.clear();
        tfVehicle.clear(); tfSchedule.clear(); tfDate.clear();
    }

    private void refreshTable() {
        table.getItems().clear();
        table.getItems().addAll(areaList);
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