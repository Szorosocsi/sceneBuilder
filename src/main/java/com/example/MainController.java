package com.example;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;


public class MainController {

    @FXML
    private TableColumn<Employee, String> cityCol;
    
    @FXML
    private TableView<Employee> empTable;

    @FXML
    private TableColumn<Employee, Integer> idCol;

    @FXML
    private TableColumn<Employee, String> nameCol;

    @FXML
    private TableColumn<Employee, Integer> salaryCol;


    @FXML
    private TextField idField;

    @FXML
    private TextField nameField;
    
    @FXML
    private TextField cityField;

    @FXML
    private TextField salaryField;




    @FXML 
    void initialize() {
        this.idCol.setCellValueFactory(new PropertyValueFactory<>("id")); 
        this.nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        this.cityCol.setCellValueFactory(new PropertyValueFactory<>("city"));
        this.salaryCol.setCellValueFactory(new PropertyValueFactory<>("salary"));
        

        this.empTable.getItems().add(
            new Employee(1, "John Doe", "New York", 50000));
        this.empTable.getItems().add(
            new Employee(2, "Jane Smith", "Los Angeles", 60000));
        this.empTable.getItems().add(
            new Employee(3, "Alice Johnson", "Chicago", 55000));
        this.empTable.getItems().add(
            new Employee(4, "Bob Brown", "Houston", 45000));
    
    }
    
    @FXML
    void onClickAddButton(ActionEvent event) {
        System.out.println("Hozzáadás...");
        this.empTable.getItems().add(
            new Employee(
                Integer.parseInt(idField.getText()),
                nameField.getText(),
                cityField.getText(),
                Integer.parseInt(salaryField.getText())
            )
        );
        clearFields();
    }

    private void clearFields() {
        idField.clear();
        nameField.clear();
        cityField.clear();
        salaryField.clear();
    }

}
