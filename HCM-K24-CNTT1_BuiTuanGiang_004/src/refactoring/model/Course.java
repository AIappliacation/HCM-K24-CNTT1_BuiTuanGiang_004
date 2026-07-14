package com.rikkei.refactoring.model;

public class Course {
    private String id;
    private String name;
    private double price;

    public Course(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}
