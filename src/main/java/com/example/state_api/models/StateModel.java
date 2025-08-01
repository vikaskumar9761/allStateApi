package com.example.state_api.models;

public class StateModel {
    private int id;
    private String name;

    public StateModel(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public StateModel() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
}
