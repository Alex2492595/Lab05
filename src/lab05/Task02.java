//https://github.com/Alex2492595/Lab05

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab05;

import java.util.HashMap;
import java.util.Map;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.GridPane;

/**
 *
 * @author Alexander Nikopoulos
 * Lab 05
 * 08/10/2025
 */
public class Task02 {
    private GridPane gridPane;
    private double subtotal = 0.0;
    private ComboBox<String> beveragesBox, appetizersBox, mainCoursesBox, dessertsBox;
    private Slider tipSlider;
    private Label subtotalLbl, taxLbl, tipLbl, tipPercentLbl, totalLbl;
    private Map<String, Double> beverages, appetizers, mainCourses, desserts;
    
    public Task02() {
        restaurantBillCalculator();
    }
    
    private void restaurantBillCalculator() {
        beverages = new HashMap<>();
        appetizers = new HashMap<>();
        mainCourses = new HashMap<>();
        desserts = new HashMap<>();
        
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
        
        subtotalLbl = new Label("Subtotal: $0.00");
        taxLbl = new Label("Tax (15%): $0.00");
        tipLbl = new Label("Tip: $0.00");
        tipPercentLbl = new Label("Tip: 0%");
        totalLbl = new Label("Total: $0.00");
        
        Button clearBtn = new Button("Clear Bill");
        
        beveragesBox = new ComboBox<>();
        appetizersBox = new ComboBox<>();
        mainCoursesBox = new ComboBox<>();
        dessertsBox = new ComboBox<>();
        
        beveragesBox.getItems().addAll(beverages.keySet());
        appetizersBox.getItems().addAll(appetizers.keySet());
        mainCoursesBox.getItems().addAll(mainCourses.keySet());
        dessertsBox.getItems().addAll(desserts.keySet());
        
        tipSlider = new Slider(0, 20, 0);
        tipSlider.setShowTickMarks(true);
        tipSlider.setShowTickLabels(true);
        tipSlider.setMajorTickUnit(5);
        tipSlider.setMinorTickCount(4);
        tipSlider.setBlockIncrement(1);
        tipSlider.setSnapToTicks(true);

        beveragesBox.valueProperty().addListener((obs, oldVal, newVal) -> {
            updateTotals();
        });
        
        appetizersBox.valueProperty().addListener((obs, oldVal, newVal) -> {
            updateTotals();
        });
        
        mainCoursesBox.valueProperty().addListener((obs, oldVal, newVal) -> {
            updateTotals();
        });
        
        dessertsBox.valueProperty().addListener((obs, oldVal, newVal) -> {
            updateTotals();
        });
        
        tipSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            updateTotals();
        });
        
        clearBtn.setOnAction(e -> {
            subtotal = 0.0;
            subtotalLbl.setText("Subtotal: $0.00");
            taxLbl.setText("Tax (15%): $0.00");
            tipLbl.setText("Tip: $0.00");
            tipPercentLbl.setText("Tip: 0%");
            totalLbl.setText("Total: $0.00");
            beveragesBox.setValue(null);
            appetizersBox.setValue(null);
            mainCoursesBox.setValue(null);
            dessertsBox.setValue(null);
            tipSlider.setValue(0);
        });
        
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
        gridPane.add(subtotalLbl, 0, 4);
        gridPane.add(taxLbl, 0, 5);
        gridPane.add(tipLbl, 0, 6);
        gridPane.add(totalLbl, 0, 7);
        gridPane.add(tipPercentLbl, 0, 8);
        gridPane.add(tipSlider, 1, 8);
        gridPane.add(clearBtn, 1, 9);
    }
    
    private void updateTotals() {
        subtotal = 0.0;

        if (beveragesBox.getValue() != null) {
            subtotal += beverages.get(beveragesBox.getValue());
        }
            
        if (appetizersBox.getValue() != null) {
            subtotal += appetizers.get(appetizersBox.getValue());
        }
        
        if (mainCoursesBox.getValue() != null) {
            subtotal += mainCourses.get(mainCoursesBox.getValue());
        }
        
        if (dessertsBox.getValue() != null) {
            subtotal += desserts.get(dessertsBox.getValue());
        }

        double tax = subtotal * 0.15;
        double tipPercent = Math.round(tipSlider.getValue());
        double tip = subtotal * (tipPercent / 100);
        double total = subtotal + tax + tip;

        subtotalLbl.setText(String.format("Subtotal: $%.2f", subtotal));
        taxLbl.setText(String.format("Tax (15%%): $%.2f", tax));
        tipLbl.setText(String.format("Tip: $%.2f", tip));
        totalLbl.setText(String.format("Total: $%.2f", total));
        tipPercentLbl.setText(String.format("Tip: %.0f%%", tipPercent));
    }

    public GridPane getGridPane() {
        return gridPane;
    }
}
