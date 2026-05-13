package Zadanie;

import java.util.ArrayList;
import java.util.List;

public class ProductDAO {
    private final List<Product> products = new ArrayList<>();
    private int nextId = 1;

    public void addProduct(Product product) {
        products.add(product);
    }

    public List<Product> getProducts() {
        return products;
    }

    public double getTotalValue() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice() * p.getQuantity();
        }
        return total;
    }

    public int getNextId() {
        return nextId++;
    }
}