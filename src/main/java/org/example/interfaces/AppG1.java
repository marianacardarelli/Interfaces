package org.example.interfaces;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class AppG1 extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(AppG1.class.getResource("views/principal-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 460, 700);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }
}
