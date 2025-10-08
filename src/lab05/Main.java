//https://github.com/Alex2492595/Lab05

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab05;

import java.util.Scanner;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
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
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter 1 for Task01 or Enter 2 for Task02: ");
        
//        Task01 task01 = new Task01();
//            
//        BorderPane root = new BorderPane();
//        root.setCenter(task01.getVBox());
//        root.setPadding(new Insets(20));
//        
//        Scene scene = new Scene(root, 800, 400);
//        
//        stage.setScene(scene);
//        stage.setTitle("Bag Order Form");
//        stage.show();
        
        Task02 task02 = new Task02();
            
        BorderPane root = new BorderPane();
        root.setCenter(task02.getGridPane());
        root.setPadding(new Insets(20));
        
        Scene scene = new Scene(root, 800, 800);
        
        stage.setScene(scene);
        stage.setTitle("Restaurant Bill Calculator");
        stage.show();
    }
}
