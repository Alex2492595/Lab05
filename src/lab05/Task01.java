//https://github.com/Alex2492595/Lab05

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab05;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 *
 * @author Alexander Nikopoulos
 * Lab 05
 * 08/10/2025
 */
public class Task01 {
    private VBox vBox;
    
    public Task01() {
        bagOrderForm();
    }
    
    private void bagOrderForm() {
        String[] bagTypes = {"Full Decorative", "Beaded", "Pirate Design", "Fringed", "Leather", "Plain"};
        
        Label bagLbl = new Label("Select Bag Style:");
        Label quantityLbl = new Label("Select Quantity:");
        Label sizeLbl = new Label("Select Size:");
        Label messageLbl = new Label("");
        
        Button orderBtn = new Button("Order");
        Button clearBtn = new Button("Clear");
        
        ObservableList<String> bagList = FXCollections.observableArrayList(bagTypes);
        
        ListView<String> listView = new ListView<>(bagList);
        listView.setPrefSize(200, 200);
        
        ComboBox<String> selectQuantities = new ComboBox<>();
        
        selectQuantities.getItems().addAll("1", "2", "3", "4", "5", "6", "7", "8", "9", "10");
        selectQuantities.setValue("1");
        selectQuantities.setVisibleRowCount(5);
        
        RadioButton radioSmall = new RadioButton("Small");
        RadioButton radioMedium = new RadioButton("Medium");
        RadioButton radioLarge = new RadioButton("Large");
        
        radioSmall.setUserData("Small");
        radioMedium.setUserData("Medium");
        radioLarge.setUserData("Large");
        
        ToggleGroup sizeGroup = new ToggleGroup();
        
        radioSmall.setToggleGroup(sizeGroup);
        radioMedium.setToggleGroup(sizeGroup);
        radioLarge.setToggleGroup(sizeGroup);
        
        orderBtn.setOnAction(e -> {
            messageLbl.setText("You ordered " + selectQuantities.getValue() + " " + 
                    sizeGroup.getSelectedToggle().getUserData() + " " + 
                    listView.getSelectionModel().getSelectedItem() + " Bag(s).");
        });
        
        clearBtn.setOnAction(e -> {
            messageLbl.setText("");
            selectQuantities.setValue("1");
            radioSmall.setSelected(false);
            radioMedium.setSelected(false);
            radioLarge.setSelected(false);
            listView.getSelectionModel().clearSelection();
        });
        
        VBox sizeBox = new VBox(20, radioSmall, radioMedium, radioLarge);
        sizeBox.setAlignment(Pos.CENTER);
        
        HBox selectionBox = new HBox(20, bagLbl, listView, quantityLbl, selectQuantities, sizeLbl, sizeBox);
        selectionBox.setAlignment(Pos.CENTER);
        
        HBox buttonBox = new HBox(20, messageLbl, orderBtn, clearBtn);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        
        vBox = new VBox(10, selectionBox, buttonBox);
        vBox.setAlignment(Pos.CENTER);
    }

    public VBox getVBox() {
        return vBox;
    }
}
