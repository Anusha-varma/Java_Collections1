package org.example.PhoneManager;

public class Phone {
    int id;
    String name;
    String brand;
    int Camera_pixels;
    double price;
    String date;

    Phone() {}

    Phone(int id, String name, String brand, int Camera_pixels, double price) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.Camera_pixels = Camera_pixels;
        this.price = price;
    }

    Phone(int id, String name, String brand, int Camera_pixels, double price, String date) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.Camera_pixels = Camera_pixels;
        this.price = price;
        this.date = date;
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

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getCamera_pixels() {
        return Camera_pixels;
    }

    public void setCamera_pixels(int camera_pixels) {
        Camera_pixels = camera_pixels;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
