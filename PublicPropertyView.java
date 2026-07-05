package com.example.sahiwal.views;

import com.example.sahiwal.models.Property;
import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import java.util.ArrayList;

public class PublicPropertyView {

    // Saari properties yahan store hongi
    private ArrayList<Property> propertyList = new ArrayList<>();

    // Table reference
    private TableView<Property> table;

    // Form fields
    private TextField tfName;
    private TextField tfType;
    private TextField tfLocation;
    private TextField tfCondition;
    private TextField tfWorker;
    private TextField tfDate;
    private TextField tfRequest;

    // ─── Poori screen return karo ───
    public VBox getView() {

        VBox mainBox = new VBox(20);
        mainBox.setPadding(new Insets(25));
        mainBox.setStyle("-fx-background-color: #f5f5f5;");

        // Title
        Label title = new Label("🏗️  Public Property Maintenance");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        title.setTextFill(Color.web("#145a32"));

        HBox underline = new HBox();
        underline.setPrefHeight(3);
        underline.setMaxWidth(310);
        underline.setStyle("-fx-background-color: #27ae60;");

        // Stats row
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

        VBox total  = makeStatCard("🏗️ Total",          "0", "#145a32");
        VBox good   = makeStatCard("✅ Good Condition",  "0", "#1a5276");
        VBox fair   = makeStatCard("🟡 Fair Condition",  "0", "#b7950b");
        VBox poor   = makeStatCard("🔴 Poor Condition",  "0", "#c0392b");

        row.getChildren().addAll(total, good, fair, poor);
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

        Label formTitle = new Label("➕  Add New Property");
        formTitle.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        formTitle.setTextFill(Color.web("#145a32"));

        // Row 1
        HBox row1 = new HBox(15);
        tfName     = createField("Property Name (e.g. Jinnah Park)");
        tfType     = createField("Type (Park/School/Hospital/Road)");
        tfLocation = createField("Location (e.g. Model Town)");
        HBox.setHgrow(tfName,     Priority.ALWAYS);
        HBox.setHgrow(tfType,     Priority.ALWAYS);
        HBox.setHgrow(tfLocation, Priority.ALWAYS);
        row1.getChildren().addAll(tfName, tfType, tfLocation);

        // Row 2
        HBox row2 = new HBox(15);
        tfCondition = createField("Condition (Good/Fair/Poor)");
        tfWorker    = createField("Assigned Worker");
        tfDate      = createField("Last Maintained (e.g. 01-05-2026)");
        tfRequest   = createField("Maintenance Request Detail");
        HBox.setHgrow(tfCondition, Priority.ALWAYS);
        HBox.setHgrow(tfWorker,    Priority.ALWAYS);
        HBox.setHgrow(tfDate,      Priority.ALWAYS);
        HBox.setHgrow(tfRequest,   Priority.ALWAYS);
        row2.getChildren().addAll(tfCondition, tfWorker, tfDate, tfRequest);

        // Buttons
        HBox btnRow = new HBox(10);
        Button btnAdd      = makeBtn("✅  Add Property",       "#145a32", "#1e8449");
        Button btnDelete   = makeBtn("🗑️  Delete",            "#c0392b", "#e74c3c");
        Button btnMaintain = makeBtn("🔧  Under Maintenance",  "#1a5276", "#2980b9");
        Button btnDone     = makeBtn("✅  Maintenance Done",   "#b7950b", "#d4ac0d");
        Button btnPoor     = makeBtn("🔴  Mark Poor",         "#922b21", "#c0392b");
        Button btnClear    = makeBtn("✖  Clear",             "#555",    "#777");

        // Add property
        btnAdd.setOnAction(e -> addProperty());

        // Delete
        btnDelete.setOnAction(e -> {
            Property sel = table.getSelectionModel().getSelectedItem();
            if (sel == null) { showAlert("Pehle property select karo!"); return; }
            propertyList.remove(sel);
            refreshTable();
        });

        // Under Maintenance
        btnMaintain.setOnAction(e -> {
            Property sel = table.getSelectionModel().getSelectedItem();
            if (sel == null) { showAlert("Pehle property select karo!"); return; }
            sel.setStatus("Under Maintenance 🔧");
            // Worker assign karo agar field mein hai
            if (!tfWorker.getText().isEmpty()) {
                sel.setWorker(tfWorker.getText().trim());
            }
            refreshTable();
        });

        // Maintenance Done
        btnDone.setOnAction(e -> {
            Property sel = table.getSelectionModel().getSelectedItem();
            if (sel == null) { showAlert("Pehle property select karo!"); return; }
            sel.setStatus("Open ✅");
            sel.setCondition("Good");
            // Date update karo agar di hai
            if (!tfDate.getText().isEmpty()) {
                sel.setLastMaintained(tfDate.getText().trim());
            }
            refreshTable();
        });

        // Mark Poor condition
        btnPoor.setOnAction(e -> {
            Property sel = table.getSelectionModel().getSelectedItem();
            if (sel == null) { showAlert("Pehle property select karo!"); return; }
            sel.setCondition("Poor 🔴");
            sel.setStatus("Needs Attention ⚠️");
            refreshTable();
        });

        btnClear.setOnAction(e -> clearForm());

        btnRow.getChildren().addAll(
                btnAdd, btnDelete, btnMaintain, btnDone, btnPoor, btnClear);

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

        Label tableTitle = new Label("📋  Properties List");
        tableTitle.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        tableTitle.setTextFill(Color.web("#145a32"));

        table = new TableView<>();
        table.setPrefHeight(220);

        // Columns
        TableColumn<Property, String> colName = new TableColumn<>("Property Name");
        colName.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getPropertyName()));
        colName.setPrefWidth(140);

        TableColumn<Property, String> colType = new TableColumn<>("Type");
        colType.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getType()));
        colType.setPrefWidth(90);

        TableColumn<Property, String> colLoc = new TableColumn<>("Location");
        colLoc.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getLocation()));
        colLoc.setPrefWidth(120);

        TableColumn<Property, String> colCond = new TableColumn<>("Condition");
        colCond.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getCondition()));
        colCond.setPrefWidth(90);

        TableColumn<Property, String> colWorker = new TableColumn<>("Worker");
        colWorker.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getWorker()));
        colWorker.setPrefWidth(110);

        TableColumn<Property, String> colDate = new TableColumn<>("Last Maintained");
        colDate.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getLastMaintained()));
        colDate.setPrefWidth(120);

        TableColumn<Property, String> colRequest = new TableColumn<>("Request");
        colRequest.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getRequest()));
        colRequest.setPrefWidth(150);

        TableColumn<Property, String> colStatus = new TableColumn<>("Status");
        colStatus.setCellValueFactory(d ->
                new javafx.beans.property.SimpleStringProperty(d.getValue().getStatus()));
        colStatus.setPrefWidth(150);

        table.getColumns().addAll(
                colName, colType, colLoc, colCond,
                colWorker, colDate, colRequest, colStatus);

        card.getChildren().addAll(tableTitle, table);
        return card;
    }

    // ─────────────────────────────────────────
    // ACTIONS
    // ─────────────────────────────────────────
    private void addProperty() {

        if (tfName.getText().isEmpty() || tfType.getText().isEmpty() ||
                tfLocation.getText().isEmpty() || tfCondition.getText().isEmpty()) {
            showAlert("Naam, Type, Location aur Condition zaruri hain!");
            return;
        }

        // Nayi property object banao (OOP)
        Property prop = new Property(
                tfName.getText().trim(),
                tfType.getText().trim(),
                tfLocation.getText().trim(),
                tfCondition.getText().trim()
        );

        // Optional fields
        if (!tfWorker.getText().isEmpty())
            prop.setWorker(tfWorker.getText().trim());

        if (!tfDate.getText().isEmpty())
            prop.setLastMaintained(tfDate.getText().trim());

        if (!tfRequest.getText().isEmpty())
            prop.setRequest(tfRequest.getText().trim());

        propertyList.add(prop);
        refreshTable();
        clearForm();
    }

    private void clearForm() {
        tfName.clear(); tfType.clear(); tfLocation.clear();
        tfCondition.clear(); tfWorker.clear();
        tfDate.clear(); tfRequest.clear();
    }

    private void refreshTable() {
        table.getItems().clear();
        table.getItems().addAll(propertyList);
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