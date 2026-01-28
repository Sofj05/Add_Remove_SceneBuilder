package com.example.demo2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class HelloController {

    @FXML
    private TextField inputField;

    @FXML private Label outputLabel;

    @FXML
    private ListView<String> listView;

    private ObservableList<String> items = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        listView.setItems(items);
    }

    @FXML
    protected void handleAdd() {
        String text = inputField.getText();

        if (!text.isEmpty()) {
            items.add(text);
            inputField.clear();
        }
    }
    @FXML
    protected void handleRemove() {
        String selectedItem = listView.getSelectionModel().getSelectedItem();

        if (selectedItem != null) {
            items.remove(selectedItem);
        }
    }
}