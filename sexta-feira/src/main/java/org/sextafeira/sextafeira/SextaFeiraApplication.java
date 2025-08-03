package org.sextafeira.sextafeira;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SextaFeiraApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(SextaFeiraApplication.class.getResource("daily-board.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 560, 620);
        stage.setTitle("Sexta-feira");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}