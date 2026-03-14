package com.jcore.patient;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class PatientApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(PatientApplication.class.getResource("patient.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1020, 700);
        stage.setTitle("Gestion de patient!");
        stage.setScene(scene);
        stage.show();
    }

}
