package org.example.ProductManager;

import java.util.*;

public class ProductManagerList {
    List<Product> products = new ArrayList<>();

    void addProduct(Product p) {
        products.add(p);
    }

    void deleteProductById(int id) {
        products.removeIf(p -> p.pid == id);
    }

    void sortByPriceDesc() {
        Collections.sort(products, (a, b) -> Double.compare(b.cost, a.cost));
    }

    List<Product> sortByRatingAsc() {
        return products.stream()
                .sorted(Comparator.comparing(Product::getRating).thenComparing(Product::getCost).reversed())
                .toList();
    }

    List<Product> sortByDiscountDesc() {
        return products.stream()
                .sorted(Comparator.comparing(Product::getDiscount).reversed())
                .toList();
    }

    List<Product> filterByCategory(String category) {
        return products.stream()
                .filter(p -> p.getCategory().equals(category))
                .toList();
    }

    List<Product> filterByBrand(String brand) {
        return products.stream()
                .filter(p -> p.getBrand().equals(brand))
                .toList();
    }

    void showProducts() {
        for (Product p : products) {
            System.out.println("ID: " + p.pid + ", Name: " + p.pname + ", Cost: " + p.cost + ", Brand: " + p.brand + ", Category: " + p.category + ", Rating: " + p.rating + ", Discount: " + p.discount);
        }
    }
}
