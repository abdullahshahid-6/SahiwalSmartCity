package com.example.sahiwal;

import com.example.sahiwal.views.ServiceSelectScreen;
import javafx.application.Application;
import javafx.stage.Stage;

// Application class — JavaFX app ka starting point
// Jab app run hoti hai, start() method pehle chalta hai
public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {

        // Sabse pehle Service Selection screen dikhao
        // Stage = window — isko agle screen ko de rahe hain
        new ServiceSelectScreen(stage).show();
    }

    public static void main(String[] args) {
        launch(args); // JavaFX app start karo
    }
}