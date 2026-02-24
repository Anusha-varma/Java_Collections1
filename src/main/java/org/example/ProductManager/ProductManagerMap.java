package org.example.ProductManager;

import java.util.*;

public class ProductManagerMap extends Product {
    HashMap<Integer, Product> products = new HashMap<>();

    void addProduct(Product p) {
        products.put(p.pid, p);
    }

    void deleteProductById(int id) {
        products.remove(id);
    }

    void sortByPriceDesc(){
        List<Map.Entry<Integer,Product>> list=new ArrayList<>(products.entrySet());
        Collections.sort(list,(a, b)-> Double.compare(b.getValue().cost,a.getValue().cost));

        products.clear();
        for(Map.Entry<Integer,Product> e:list){
            products.put(e.getKey(),e.getValue());
        }
    }
    List<Product> sortByRatingAsc(){
//        List<Map.Entry<Integer,Product>> list=new ArrayList<>(products.entrySet());
//        Collections.sort(list,(a, b)-> Integer.compare(a.getValue().rating,b.getValue().rating));
//        products.clear();
//        for(Map.Entry<Integer,Product> e:list){
//            products.put(e.getKey(),e.getValue());
//        }
        return products.values().stream()
                .sorted(Comparator.comparing(Product::getRating).thenComparing(Product::getCost).reversed()).toList();
    }
    List<Product> sortByDiscountDesc() {
//        List<Map.Entry<Integer, Product>> list = new ArrayList<>(products.entrySet());
//        Collections.sort(list, (a, b) -> Integer.compare(b.getValue().discount, a.getValue().discount));
//        products.clear();
//        for (Map.Entry<Integer, Product> e : list) {
//            products.put(e.getKey(), e.getValue());
//        }
        return products.values().stream()
                .sorted(Comparator.comparing(Product::getDiscount).reversed()).toList();

    }

    List<Product> filterByCategory(String category) {
//        List<Product> filtered = new ArrayList<>();
//        for (Product p : products.values()) {
//            String c = p.category.toLowerCase();
//            if (c.equals(category)) {
//                filtered.add(p);
//            }
//        }
//        return filtered;
        return products.values().stream().filter(p->p.getCategory().equals(category)).toList();
    }


    List<Product> filterByBrand(String brand){
        return products.values().stream().filter(p->p.getBrand().equals(brand)).toList();
    }

    void showProducts() {
        for (Product p : products.values()) {
            System.out.println("ID: " + p.pid + ", Name: " + p.pname + ", Cost: " + p.cost + ", Brand: " + p.brand + ", Category: " + p.category + ", Rating: " + p.rating + ", Discount: " + p.discount);
        }
    }
}
