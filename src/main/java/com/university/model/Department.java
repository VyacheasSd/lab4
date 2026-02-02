package com.university.model;

import javafx.beans.property.*;

public class Department {
    private final IntegerProperty id;
    private final StringProperty name;
    private final StringProperty shortName;
    private final StringProperty head;
    private final StringProperty phone;
    private final StringProperty facultyName;

    private static int counter = 1;

    public Department() {
        this(null, null, null, null, null);
    }

    public Department(String name, String shortName, String head, String phone, String facultyName) {
        this.id = new SimpleIntegerProperty(counter++);
        this.name = new SimpleStringProperty(name);
        this.shortName = new SimpleStringProperty(shortName);
        this.head = new SimpleStringProperty(head);
        this.phone = new SimpleStringProperty(phone);
        this.facultyName = new SimpleStringProperty(facultyName);
    }

    public int getId() {
        return id.get();
    }

    public IntegerProperty idProperty() {
        return id;
    }

    public void setId(int id) {
        this.id.set(id);
    }

    public String getName() {
        return name.get();
    }

    public void setName(String name) {
        this.name.set(name);
    }

    public StringProperty nameProperty() {
        return name;
    }

    public String getShortName() {
        return shortName.get();
    }

    public void setShortName(String shortName) {
        this.shortName.set(shortName);
    }

    public StringProperty shortNameProperty() {
        return shortName;
    }

    public String getHead() {
        return head.get();
    }

    public void setHead(String head) {
        this.head.set(head);
    }

    public StringProperty headProperty() {
        return head;
    }

    public String getPhone() {
        return phone.get();
    }

    public void setPhone(String phone) {
        this.phone.set(phone);
    }

    public StringProperty phoneProperty() {
        return phone;
    }

    public String getFacultyName() {
        return facultyName.get();
    }

    public void setFacultyName(String facultyName) {
        this.facultyName.set(facultyName);
    }

    public StringProperty facultyNameProperty() {
        return facultyName;
    }

    @Override
    public String toString() {
        return name.get() + " (" + shortName.get() + ")";
    }
}