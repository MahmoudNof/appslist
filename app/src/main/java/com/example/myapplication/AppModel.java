package com.example.myapplication;

public class AppModel {

    String name;
    int icon;

    public AppModel(String name, int icon) {
        this.name = name;
        this.icon = icon;
    }

    public String getName() {
        return name;
    }

    public int getIcon() {
        return icon;
    }
}