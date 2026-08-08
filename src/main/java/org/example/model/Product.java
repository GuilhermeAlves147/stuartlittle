package org.example.model;

public class Product {
    private String name;
    private Double value;
    private int quantity;
    private int id;
    public Product(String name, double value, int quantity,int id) {
        this.name = name;
        this.value = value;
        this.quantity = quantity;
        this.id = id;
    }
    public Product(){}
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
        this.value = value;
    }



}
