package com.university.controller;

import com.university.model.UniversityModel;
import com.university.model.Faculty;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import javafx.util.converter.IntegerStringConverter;

public class FacultyController {
    @FXML private TextField nameField;
    @FXML private TextField shortNameField;
    @FXML private TextField deanField;
    @FXML private TextField phoneField;
    @FXML private Button saveButton;
    @FXML private Button cancelButton;

    private Stage dialogStage;
    private Faculty faculty;
    private UniversityModel model;
    private boolean okClicked = false;

    public void setDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
    }

    public void setFaculty(Faculty faculty) {
        this.faculty = faculty;
        if (faculty != null) {
            nameField.setText(faculty.getName());
            shortNameField.setText(faculty.getShortName());
            deanField.setText(faculty.getDean());
            phoneField.setText(faculty.getPhone());
        }
    }

    public void setModel(UniversityModel model) {
        this.model = model;
    }

    public boolean isOkClicked() {
        return okClicked;
    }

    @FXML
    private void handleSave() {
        if (isInputValid()) {
            if (faculty == null) {
                faculty = new Faculty(
                        nameField.getText(),
                        shortNameField.getText(),
                        deanField.getText(),
                        phoneField.getText()
                );
                model.addFaculty(faculty);
            } else {
                faculty.setName(nameField.getText());
                faculty.setShortName(shortNameField.getText());
                faculty.setDean(deanField.getText());
                faculty.setPhone(phoneField.getText());
                model.updateFaculty(faculty);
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
            errorMessage += "Введите название факультета!\n";
        }
        if (shortNameField.getText() == null || shortNameField.getText().trim().isEmpty()) {
            errorMessage += "Введите сокращенное название!\n";
        }
        if (deanField.getText() == null || deanField.getText().trim().isEmpty()) {
            errorMessage += "Введите ФИО декана!\n";
        }
        if (phoneField.getText() == null || phoneField.getText().trim().isEmpty()) {
            errorMessage += "Введите телефон!\n";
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