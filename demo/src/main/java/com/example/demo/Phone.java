package com.example.demo;

public class Phone {
    private String brand;
    private String model;
    private int cameraScore;
    private int storage;
    private int ram;
    private double price;

    public Phone(String brand, String model, int cameraScore, int storage, int ram, double price) {
        this.brand = brand;
        this.model = model;
        this.cameraScore = cameraScore;
        this.storage = storage;
        this.ram = ram;
        this.price = price;
    }

    // Getter ve Setter Metotları
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public int getCameraScore() { return cameraScore; }
    public void setCameraScore(int cameraScore) { this.cameraScore = cameraScore; }
    public int getStorage() { return storage; }
    public void setStorage(int storage) { this.storage = storage; }
    public int getRam() { return ram; }
    public void setRam(int ram) { this.ram = ram; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}