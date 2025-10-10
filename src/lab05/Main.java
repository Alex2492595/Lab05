//https://github.com/Alex2492595/Lab05

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab05;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author Alexander Nikopoulos
 * Lab 05
 * 08/10/2025
 */
public class Main extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        Button task01Btn = new Button("Open Task01");
        Button task02Btn = new Button("Open Task02");
        
        task01Btn.setOnAction(e -> {
            Task01 task01 = new Task01();

            BorderPane root = new BorderPane();
            root.setCenter(task01.getVBox());
            root.setPadding(new Insets(20));

            Scene scene = new Scene(root, 800, 400);
            
            stage.setScene(scene);
            stage.setTitle("Bag Order Form");
            stage.show();
        });
        
        task02Btn.setOnAction(e -> {
            Task02 task02 = new Task02();

            BorderPane root = new BorderPane();
            root.setCenter(task02.getGridPane());
            root.setPadding(new Insets(20));

            Scene scene = new Scene(root, 800, 600);
            stage.setScene(scene);
            stage.setTitle("Restaurant Bill Calculator");
            stage.show();
        });
        
        VBox root = new VBox(20, task01Btn, task02Btn);
        root.setPadding(new Insets(50));
        root.setAlignment(Pos.CENTER);
        
        Scene scene = new Scene(root, 400, 200);
        
        stage.setScene(scene);
        stage.setTitle("Choose Task");
        stage.show();
    }
}
