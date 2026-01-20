package com.example.demo1;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader mainLoader = new FXMLLoader(
                HelloApplication.class.getResource("e2.fxml")
        );
        Scene mainScene = new Scene(mainLoader.load(), 600, 550);

        primaryStage.setTitle("Hello!");
        primaryStage.setMinWidth(600);
        primaryStage.setMinHeight(600);
        primaryStage.setScene(mainScene);
        primaryStage.show();


        FXMLLoader editLoader = new FXMLLoader(
                HelloApplication.class.getResource("e1.fxml")
        );
        Scene editScene = new Scene(editLoader.load(), 400, 300);

        Stage editStage = new Stage();
        editStage.setTitle("Edit Window");
        editStage.setScene(editScene);
        editStage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
