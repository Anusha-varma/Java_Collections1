package org.example.ProductManager;

public class Product implements Comparable {
int pid;
String pname;
double cost;
String brand;
String category;
int rating;
int discount;

    public Product() {
    }

    public Product(int pid, String pname, double cost, String brand, String category, int rating, int discount) {
        this.pid = pid;
        this.pname = pname;
        this.cost = cost;
        this.brand = brand;
        this.category = category;
        this.rating = rating;
        this.discount = discount;
    }

    public int getPid() {
        return pid;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public String getPname() {
        return pname;
    }

    public void setPname(String pname) {
        this.pname = pname;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public int getDiscount() {
        return discount;
    }

    public void setDiscount(int discount) {
        this.discount = discount;
    }

    @Override
    public int compareTo(Object o) {
        return 0;
    }
}
