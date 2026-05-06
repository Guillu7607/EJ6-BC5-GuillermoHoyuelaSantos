package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        Button button1 = new Button("Botón 1");
        Button button2 = new Button("Botón 2");
        Button button3 = new Button("Botón 3");
        Button button4 = new Button("Botón 4");
        Button button5 = new Button("Botón 5");
        BorderPane borderPane = new BorderPane();
        borderPane.setTop(button1);
        borderPane.setBottom(button2);
        borderPane.setLeft(button3);
        borderPane.setRight(button4);
        borderPane.setCenter(button5);

        Scene scene = new Scene(borderPane, 300, 200);
        primaryStage.setTitle("Ejemplo de Layouts en JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
