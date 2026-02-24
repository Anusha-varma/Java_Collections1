package org.example.ProductManager;

import java.util.List;

public class Main{
    public static void main(String[] args) {
        //ProductManagerMap Validation
        ProductManagerMap pm=new ProductManagerMap();
        pm.addProduct(new Product(101,"Laptop",999.99,"Dell","Electronics",4,10));
        pm.addProduct(new Product(102,"Smartphone",799.99,"Apple","Electronics",5,15));
        pm.addProduct(new Product(103,"Headphones",199.99,"Sony","Audio",4,20));
        pm.showProducts();
        System.out.println();
        pm.deleteProductById(102);
        pm.showProducts();
        List<Product> filtered=pm.filterByBrand("Sony");
        System.out.println("Filtered by brand 'Sony':\n");
        for(Product p:filtered){
            System.out.println("ID: " + p.pid + ", Name: " + p.pname + ", Cost: " + p.cost + ", Brand: " + p.brand + ", Category: " + p.category + ", Rating: " + p.rating + ", Discount: " + p.discount);
        }

        //ProductManagerList Validation
        ProductManagerList pml = new ProductManagerList();
        pml.addProduct(new Product(201, "Tablet", 599.99, "Samsung", "Electronics", 4, 12));
        pml.addProduct(new Product(202, "Smartwatch", 299.99, "Apple", "Wearables", 5, 8));
        pml.addProduct(new Product(203, "Speaker", 149.99, "Sony", "Audio", 3, 25));
        pml.addProduct(new Product(204, "Camera", 899.99, "Sony", "Electronics", 4, 18));

        System.out.println("All Products:");
        pml.showProducts();

        System.out.println("\nAfter deleting product ID 202:");
        pml.deleteProductById(202);
        pml.showProducts();

        System.out.println("\nFiltered by brand 'Sony':");
        List<Product> filteredList = pml.filterByBrand("Sony");
        for (Product p : filteredList) {
            System.out.println("ID: " + p.pid + ", Name: " + p.pname + ", Cost: " + p.cost + ", Brand: " + p.brand + ", Category: " + p.category + ", Rating: " + p.rating + ", Discount: " + p.discount);
        }

        System.out.println("\nFiltered by category 'Electronics':");
        List<Product> filteredByCategory = pml.filterByCategory("Electronics");
        for (Product p : filteredByCategory) {
            System.out.println("ID: " + p.pid + ", Name: " + p.pname + ", Cost: " + p.cost + ", Brand: " + p.brand + ", Category: " + p.category + ", Rating: " + p.rating + ", Discount: " + p.discount);
        }

        System.out.println("\nSorted by discount (descending):");
        List<Product> sortedByDiscount = pml.sortByDiscountDesc();
        for (Product p : sortedByDiscount) {
            System.out.println("ID: " + p.pid + ", Name: " + p.pname + ", Cost: " + p.cost + ", Discount: " + p.discount + "%");
        }

        System.out.println("\nSorted by rating (ascending):");
        List<Product> sortedByRating = pml.sortByRatingAsc();
        for (Product p : sortedByRating) {
            System.out.println("ID: " + p.pid + ", Name: " + p.pname + ", Rating: " + p.rating);
        }
    }
}