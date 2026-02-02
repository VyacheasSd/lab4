package com.university;

import com.university.model.UniversityModel;
import com.university.controller.MainController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        UniversityModel model = new UniversityModel();

        FXMLLoader fxmlLoader = new FXMLLoader(MainApp.class.getResource("/view/MainView.fxml"));
        Parent root = fxmlLoader.load();

        MainController controller = fxmlLoader.getController();
        controller.setModel(model);

        Scene scene = new Scene(root, 1000, 600);
        stage.setTitle("Управление университетом");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}