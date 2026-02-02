package com.university.controller;

import com.university.model.*;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Callback;

import java.io.IOException;

public class MainController {
    @FXML private BorderPane mainPane;

    @FXML private TableView<Faculty> facultyTable;
    @FXML private TableColumn<Faculty, Number> facultyIdColumn;
    @FXML private TableColumn<Faculty, String> facultyNameColumn;
    @FXML private TableColumn<Faculty, String> facultyShortNameColumn;
    @FXML private TableColumn<Faculty, String> facultyDeanColumn;
    @FXML private TableColumn<Faculty, String> facultyPhoneColumn;

    @FXML private TableView<Department> departmentTable;
    @FXML private TableColumn<Department, Number> departmentIdColumn;
    @FXML private TableColumn<Department, String> departmentNameColumn;
    @FXML private TableColumn<Department, String> departmentShortNameColumn;
    @FXML private TableColumn<Department, String> departmentHeadColumn;
    @FXML private TableColumn<Department, String> departmentPhoneColumn;
    @FXML private TableColumn<Department, String> departmentFacultyColumn;

    @FXML private TextField facultySearchField;
    @FXML private TextField departmentSearchField;
    @FXML private ComboBox<String> facultyFilterCombo;

    @FXML private Label facultyCountLabel;
    @FXML private Label departmentCountLabel;

    private UniversityModel model;
    private FilteredList<Faculty> filteredFaculties;
    private FilteredList<Department> filteredDepartments;

    public void setModel(UniversityModel model) {
        this.model = model;
        initializeTables();
        setupFiltering();
        updateCounters();
        setupFacultyFilter();
    }

    @FXML
    private void initialize() {
        setupFacultyTable();
        setupDepartmentTable();
    }

    private void setupFacultyTable() {
        facultyIdColumn.setCellValueFactory(cellData -> cellData.getValue().idProperty());
        facultyNameColumn.setCellValueFactory(cellData -> cellData.getValue().nameProperty());
        facultyShortNameColumn.setCellValueFactory(cellData -> cellData.getValue().shortNameProperty());
        facultyDeanColumn.setCellValueFactory(cellData -> cellData.getValue().deanProperty());
        facultyPhoneColumn.setCellValueFactory(cellData -> cellData.getValue().phoneProperty());

        facultyTable.setRowFactory(tv -> {
            TableRow<Faculty> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (event.getClickCount() == 2 && !row.isEmpty()) {
                    handleEditFaculty();
                }
            });
            return row;
        });
    }

    private void setupDepartmentTable() {
        departmentIdColumn.setCellValueFactory(cellData -> cellData.getValue().idProperty());
        departmentNameColumn.setCellValueFactory(cellData -> cellData.getValue().nameProperty());
        departmentShortNameColumn.setCellValueFactory(cellData -> cellData.getValue().shortNameProperty());
        departmentHeadColumn.setCellValueFactory(cellData -> cellData.getValue().headProperty());
        departmentPhoneColumn.setCellValueFactory(cellData -> cellData.getValue().phoneProperty());
        departmentFacultyColumn.setCellValueFactory(cellData -> cellData.getValue().facultyNameProperty());

        departmentTable.setRowFactory(tv -> {
            TableRow<Department> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (event.getClickCount() == 2 && !row.isEmpty()) {
                    handleEditDepartment();
                }
            });
            return row;
        });
    }

    private void initializeTables() {
        facultyTable.setItems(model.getSortedFaculties());
        departmentTable.setItems(model.getSortedDepartments());

        model.getSortedFaculties().comparatorProperty().bind(facultyTable.comparatorProperty());
        model.getSortedDepartments().comparatorProperty().bind(departmentTable.comparatorProperty());
    }

    private void setupFiltering() {
        filteredFaculties = model.getFilteredFaculties();
        filteredDepartments = model.getFilteredDepartments();

        facultySearchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredFaculties.setPredicate(faculty -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }

                String lowerCaseFilter = newValue.toLowerCase();
                return faculty.getName().toLowerCase().contains(lowerCaseFilter) ||
                        faculty.getShortName().toLowerCase().contains(lowerCaseFilter) ||
                        faculty.getDean().toLowerCase().contains(lowerCaseFilter) ||
                        faculty.getPhone().toLowerCase().contains(lowerCaseFilter);
            });
        });

        departmentSearchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredDepartments.setPredicate(department -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }

                String lowerCaseFilter = newValue.toLowerCase();
                return department.getName().toLowerCase().contains(lowerCaseFilter) ||
                        department.getShortName().toLowerCase().contains(lowerCaseFilter) ||
                        department.getHead().toLowerCase().contains(lowerCaseFilter) ||
                        department.getPhone().toLowerCase().contains(lowerCaseFilter) ||
                        department.getFacultyName().toLowerCase().contains(lowerCaseFilter);
            });
        });
    }

    private void setupFacultyFilter() {
        facultyFilterCombo.getItems().add("Все факультеты");
        facultyFilterCombo.getItems().addAll(model.getFacultyNames());
        facultyFilterCombo.setValue("Все факультеты");

        facultyFilterCombo.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue.equals("Все факультеты")) {
                filteredDepartments.setPredicate(department -> true);
            } else {
                String selectedFaculty = newValue.split(" \\(")[0];
                filteredDepartments.setPredicate(department ->
                        department.getFacultyName().equals(selectedFaculty));
            }
        });
    }

    private void updateCounters() {
        facultyCountLabel.setText("Факультетов: " + model.getFacultyList().size());
        departmentCountLabel.setText("Кафедр: " + model.getDepartmentList().size());
    }

    @FXML
    private void handleAddFaculty() {
        showFacultyDialog(null);
    }

    @FXML
    private void handleEditFaculty() {
        Faculty selectedFaculty = facultyTable.getSelectionModel().getSelectedItem();
        if (selectedFaculty != null) {
            showFacultyDialog(selectedFaculty);
        } else {
            showAlert("Выберите факультет для редактирования");
        }
    }

    @FXML
    private void handleDeleteFaculty() {
        Faculty selectedFaculty = facultyTable.getSelectionModel().getSelectedItem();
        if (selectedFaculty != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Подтверждение удаления");
            alert.setHeaderText("Удаление факультета");
            alert.setContentText("Вы уверены, что хотите удалить факультет: " + selectedFaculty.getName() + "?");

            if (alert.showAndWait().get() == ButtonType.OK) {
                model.removeFaculty(selectedFaculty);
                updateCounters();
                setupFacultyFilter();
            }
        } else {
            showAlert("Выберите факультет для удаления");
        }
    }

    @FXML
    private void handleAddDepartment() {
        showDepartmentDialog(null);
    }

    @FXML
    private void handleEditDepartment() {
        Department selectedDepartment = departmentTable.getSelectionModel().getSelectedItem();
        if (selectedDepartment != null) {
            showDepartmentDialog(selectedDepartment);
        } else {
            showAlert("Выберите кафедру для редактирования");
        }
    }

    @FXML
    private void handleDeleteDepartment() {
        Department selectedDepartment = departmentTable.getSelectionModel().getSelectedItem();
        if (selectedDepartment != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Подтверждение удаления");
            alert.setHeaderText("Удаление кафедры");
            alert.setContentText("Вы уверены, что хотите удалить кафедру: " + selectedDepartment.getName() + "?");

            if (alert.showAndWait().get() == ButtonType.OK) {
                model.removeDepartment(selectedDepartment);
                updateCounters();
            }
        } else {
            showAlert("Выберите кафедру для удаления");
        }
    }

    @FXML
    private void handleRefresh() {
        facultyTable.refresh();
        departmentTable.refresh();
        updateCounters();
        setupFacultyFilter();
    }

    private void showFacultyDialog(Faculty faculty) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/FacultyView.fxml"));
            Parent root = loader.load();

            FacultyController controller = loader.getController();
            controller.setFaculty(faculty);
            controller.setModel(model);

            Stage dialogStage = new Stage();
            dialogStage.setTitle(faculty == null ? "Добавить факультет" : "Редактировать факультет");
            dialogStage.initModality(Modality.WINDOW_MODAL);
            dialogStage.initOwner(mainPane.getScene().getWindow());
            dialogStage.setScene(new Scene(root));

            controller.setDialogStage(dialogStage);
            dialogStage.showAndWait();

            updateCounters();
            setupFacultyFilter();

        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Ошибка загрузки диалога");
        }
    }

    private void showDepartmentDialog(Department department) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/DepartmentView.fxml"));
            Parent root = loader.load();

            DepartmentController controller = loader.getController();
            controller.setDepartment(department);
            controller.setModel(model);

            Stage dialogStage = new Stage();
            dialogStage.setTitle(department == null ? "Добавить кафедру" : "Редактировать кафедру");
            dialogStage.initModality(Modality.WINDOW_MODAL);
            dialogStage.initOwner(mainPane.getScene().getWindow());
            dialogStage.setScene(new Scene(root));

            controller.setDialogStage(dialogStage);
            dialogStage.showAndWait();

            updateCounters();

        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Ошибка загрузки диалога");
        }
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Внимание");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}