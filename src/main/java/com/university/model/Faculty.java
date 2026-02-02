package com.university.model;

import javafx.beans.property.*;

public class Faculty {
    private final IntegerProperty id;
    private final StringProperty name;
    private final StringProperty shortName;
    private final StringProperty dean;
    private final StringProperty phone;

    private static int counter = 1;

    public Faculty() {
        this(null, null, null, null);
    }

    public Faculty(String name, String shortName, String dean, String phone) {
        this.id = new SimpleIntegerProperty(counter++);
        this.name = new SimpleStringProperty(name);
        this.shortName = new SimpleStringProperty(shortName);
        this.dean = new SimpleStringProperty(dean);
        this.phone = new SimpleStringProperty(phone);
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

    public String getDean() {
        return dean.get();
    }

    public void setDean(String dean) {
        this.dean.set(dean);
    }

    public StringProperty deanProperty() {
        return dean;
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

    @Override
    public String toString() {
        return name.get() + " (" + shortName.get() + ")";
    }
}