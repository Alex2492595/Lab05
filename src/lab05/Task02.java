//https://github.com/Alex2492595/Lab05

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab05;

import java.util.HashMap;
import java.util.Map;
import javafx.geometry.Pos;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

/**
 *
 * @author Alexander Nikopoulos
 * Lab 05
 * 08/10/2025
 */
public class Task02 {
    private GridPane gridPane;
    
    public Task02() {
        restaurantBillCalculator();
    }
    
    private void restaurantBillCalculator() {
        Map<String, Double> beverages = new HashMap<>();
        Map<String, Double> appetizers = new HashMap<>();
        Map<String, Double> mainCourses = new HashMap<>();
        Map<String, Double> desserts = new HashMap<>();
        
        beverages.put("Coffee", 2.50);
        beverages.put("Tea", 2.00);
        beverages.put("Soft Drink", 1.75);
        beverages.put("Water", 2.95);
        beverages.put("Milk", 1.5);
        beverages.put("Juice", 2.5);
        
        appetizers.put("Soup", 4.50);
        appetizers.put("Salad", 3.75);
        appetizers.put("Spring Rolls", 5.25);
        appetizers.put("Garlic Bread", 3.00);
        appetizers.put("Chips and Salsa", 6.95);
        
        mainCourses.put("Steak", 15.00);
        mainCourses.put("Grilled Chicken", 13.50);
        mainCourses.put("Chicken Alfredo", 13.95);
        mainCourses.put("Turkey Club", 11.90);
        mainCourses.put("Shrimp Scampi", 18.99);
        mainCourses.put("Pasta", 11.75);
        mainCourses.put("Fish and Chips", 12.25);
        
        desserts.put("Apple Pie", 5.95);
        desserts.put("Carrot Cake", 4.50);
        desserts.put("Mud Pie", 4.75);
        desserts.put("Pudding", 3.25);
        desserts.put("Apple Crisp", 5.98);
        
        Label beveragesLbl = new Label("Beverages:");
        Label appetizersLbl = new Label("Appetizers:");
        Label mainCoursesLbl = new Label("Main Courses:");
        Label dessertsLbl = new Label("Desserts:");
        Label totalLbl = new Label("Total: $0.00");
        
        ComboBox<String> beveragesBox = new ComboBox<>();
        ComboBox<String> appetizersBox = new ComboBox<>();
        ComboBox<String> mainCoursesBox = new ComboBox<>();
        ComboBox<String> dessertsBox = new ComboBox<>();
        
        beveragesBox.getItems().addAll(beverages.keySet());
        appetizersBox.getItems().addAll(appetizers.keySet());
        mainCoursesBox.getItems().addAll(mainCourses.keySet());
        dessertsBox.getItems().addAll(desserts.keySet());
        
        beveragesBox.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                double beveragesPrice = beverages.get(newVal);
            }
        });
        
        //totalLbl.setText(String.format("Total: $%.2f", price));
        
        gridPane = new GridPane();
        gridPane.setVgap(10);
        gridPane.setHgap(10);
        gridPane.setAlignment(Pos.CENTER);
        
        gridPane.add(beveragesLbl, 0, 0);
        gridPane.add(appetizersLbl, 0, 1);
        gridPane.add(mainCoursesLbl, 0, 2);
        gridPane.add(dessertsLbl, 0, 3);
        gridPane.add(beveragesBox, 1, 0);
        gridPane.add(appetizersBox, 1, 1);
        gridPane.add(mainCoursesBox, 1, 2);
        gridPane.add(dessertsBox, 1, 3);
        gridPane.add(totalLbl, 0, 4);
    }

    public GridPane getGridPane() {
        return gridPane;
    }
}
