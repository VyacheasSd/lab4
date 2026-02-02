package com.university.controller;

import com.university.model.UniversityModel;
import com.university.model.Department;
import com.university.model.Faculty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class DepartmentController {
    @FXML private TextField nameField;
    @FXML private TextField shortNameField;
    @FXML private TextField headField;
    @FXML private TextField phoneField;
    @FXML private ComboBox<String> facultyCombo;
    @FXML private Button saveButton;
    @FXML private Button cancelButton;

    private Stage dialogStage;
    private Department department;
    private UniversityModel model;
    private boolean okClicked = false;
    private ObservableList<String> facultyNames = FXCollections.observableArrayList();

    public void setDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
    }

    public void setDepartment(Department department) {
        this.department = department;
        if (department != null) {
            nameField.setText(department.getName());
            shortNameField.setText(department.getShortName());
            headField.setText(department.getHead());
            phoneField.setText(department.getPhone());
            facultyCombo.setValue(department.getFacultyName());
        }
    }

    public void setModel(UniversityModel model) {
        this.model = model;
        initializeFacultyCombo();
    }

    private void initializeFacultyCombo() {
        for (Faculty faculty : model.getFacultyList()) {
            facultyNames.add(faculty.getName());
        }
        facultyCombo.setItems(facultyNames);
        if (!facultyNames.isEmpty() && department == null) {
            facultyCombo.setValue(facultyNames.get(0));
        }
    }

    public boolean isOkClicked() {
        return okClicked;
    }

    @FXML
    private void handleSave() {
        if (isInputValid()) {
            if (department == null) {
                department = new Department(
                        nameField.getText(),
                        shortNameField.getText(),
                        headField.getText(),
                        phoneField.getText(),
                        facultyCombo.getValue()
                );
                model.addDepartment(department);
            } else {
                department.setName(nameField.getText());
                department.setShortName(shortNameField.getText());
                department.setHead(headField.getText());
                department.setPhone(phoneField.getText());
                department.setFacultyName(facultyCombo.getValue());
                model.updateDepartment(department);
            }

            okClicked = true;
            dialogStage.close();
        }
    }

    @FXML
    private void handleCancel() {
        dialogStage.close();
    }

    private boolean isInputValid() {
        String errorMessage = "";

        if (nameField.getText() == null || nameField.getText().trim().isEmpty()) {
            errorMessage += "Введите название кафедры!\n";
        }
        if (shortNameField.getText() == null || shortNameField.getText().trim().isEmpty()) {
            errorMessage += "Введите сокращенное название!\n";
        }
        if (headField.getText() == null || headField.getText().trim().isEmpty()) {
            errorMessage += "Введите ФИО заведующего!\n";
        }
        if (phoneField.getText() == null || phoneField.getText().trim().isEmpty()) {
            errorMessage += "Введите телефон!\n";
        }
        if (facultyCombo.getValue() == null || facultyCombo.getValue().trim().isEmpty()) {
            errorMessage += "Выберите факультет!\n";
        }

        if (errorMessage.isEmpty()) {
            return true;
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.initOwner(dialogStage);
            alert.setTitle("Ошибка ввода");
            alert.setHeaderText("Пожалуйста, исправьте ошибки");
            alert.setContentText(errorMessage);
            alert.showAndWait();
            return false;
        }
    }
}