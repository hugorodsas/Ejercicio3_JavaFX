package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        Label label = new Label("Aqui sale el mensaje");
        Button button1 = new Button("Haz Click aqui");
        button1.setOnAction(e -> {
            label.setText("Mensaje cambiado al hacer clic");
        });
        VBox layout = new VBox(10);
        layout.getChildren().addAll(label,button1);

        Scene scene = new Scene(layout, 300, 200);
        primaryStage.setTitle("Aplicacion  de clic de boton");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}




