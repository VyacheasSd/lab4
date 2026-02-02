package com.university.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;

public class UniversityModel {
    private final ObservableList<Faculty> facultyList;
    private final ObservableList<Department> departmentList;
    private final FilteredList<Faculty> filteredFaculties;
    private final FilteredList<Department> filteredDepartments;
    private final SortedList<Faculty> sortedFaculties;
    private final SortedList<Department> sortedDepartments;

    public UniversityModel() {
        facultyList = FXCollections.observableArrayList(
                faculty -> new javafx.beans.Observable[] {
                        faculty.nameProperty(),
                        faculty.shortNameProperty(),
                        faculty.deanProperty(),
                        faculty.phoneProperty()
                }
        );

        departmentList = FXCollections.observableArrayList(
                department -> new javafx.beans.Observable[] {
                        department.nameProperty(),
                        department.shortNameProperty(),
                        department.headProperty(),
                        department.phoneProperty(),
                        department.facultyNameProperty()
                }
        );

        filteredFaculties = new FilteredList<>(facultyList, p -> true);
        filteredDepartments = new FilteredList<>(departmentList, p -> true);

        sortedFaculties = new SortedList<>(filteredFaculties);
        sortedDepartments = new SortedList<>(filteredDepartments);

        loadSampleData();
    }

    private void loadSampleData() {
        facultyList.addAll(
                new Faculty("Факультет компьютерных наук", "ФКН", "Иванов Иван Иванович", "+7 (495) 111-22-33"),
                new Faculty("Инженерный факультет", "ИФ", "Петров Петр Петрович", "+7 (495) 222-33-44"),
                new Faculty("Экономический факультет", "ЭФ", "Сидоров Сидор Сидорович", "+7 (495) 333-44-55"),
                new Faculty("Юридический факультет", "ЮФ", "Алексеев Алексей Алексеевич", "+7 (495) 444-55-66"),
                new Faculty("Медицинский факультет", "МФ", "Борисов Борис Борисович", "+7 (495) 555-66-77")
        );

        departmentList.addAll(
                new Department("Кафедра программирования", "КП", "Кузнецов К.К.", "+7 (495) 666-77-88", "ФКН"),
                new Department("Кафедра математики", "КМ", "Васильев В.В.", "+7 (495) 777-88-99", "ФКН"),
                new Department("Кафедра физики", "КФ", "Дмитриев Д.Д.", "+7 (495) 888-99-00", "ИФ"),
                new Department("Кафедра экономики", "КЭ", "Егоров Е.Е.", "+7 (495) 999-00-11", "ЭФ"),
                new Department("Кафедра права", "КПр", "Федоров Ф.Ф.", "+7 (495) 000-11-22", "ЮФ"),
                new Department("Кафедра анатомии", "КА", "Григорьев Г.Г.", "+7 (495) 111-22-33", "МФ")
        );
    }

    public ObservableList<Faculty> getFacultyList() {
        return facultyList;
    }

    public ObservableList<Department> getDepartmentList() {
        return departmentList;
    }

    public FilteredList<Faculty> getFilteredFaculties() {
        return filteredFaculties;
    }

    public FilteredList<Department> getFilteredDepartments() {
        return filteredDepartments;
    }

    public SortedList<Faculty> getSortedFaculties() {
        return sortedFaculties;
    }

    public SortedList<Department> getSortedDepartments() {
        return sortedDepartments;
    }

    public void addFaculty(Faculty faculty) {
        facultyList.add(faculty);
    }

    public void addDepartment(Department department) {
        departmentList.add(department);
    }

    public void updateFaculty(Faculty faculty) {
        int index = facultyList.indexOf(faculty);
        if (index != -1) {
            facultyList.set(index, faculty);
        }
    }

    public void updateDepartment(Department department) {
        int index = departmentList.indexOf(department);
        if (index != -1) {
            departmentList.set(index, department);
        }
    }

    public void removeFaculty(Faculty faculty) {
        facultyList.remove(faculty);
    }

    public void removeDepartment(Department department) {
        departmentList.remove(department);
    }

    public ObservableList<String> getFacultyNames() {
        ObservableList<String> names = FXCollections.observableArrayList();
        for (Faculty faculty : facultyList) {
            names.add(faculty.getName() + " (" + faculty.getShortName() + ")");
        }
        return names;
    }
}