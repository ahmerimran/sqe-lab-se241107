package com.sqelab.lab05;

import java.util.LinkedHashMap;
import java.util.Map;

public class ShoppingCart {

    private final Map<String, Double> prices = new LinkedHashMap<>();
    private final Map<String, Integer> quantities = new LinkedHashMap<>();
    private int discountPercent = 0;

    // REQ-1 and REQ-2: add an item (same name again increases the quantity)
    public void addItem(String name, double price, int quantity) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name must not be empty");
        }
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be more than 0");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be more than 0");
        }
        if (quantities.containsKey(name)) {
            quantities.put(name, quantities.get(name) + quantity);
            prices.put(name, price);
        } else {
            prices.put(name, price);
            quantities.put(name, quantity);
        }
    }

    // REQ-5: remove an item, true if it was in the cart
    public boolean removeItem(String name) {
        if (!quantities.containsKey(name)) {
            return false;
        }
        quantities.remove(name);
        prices.remove(name);
        return true;
    }

    // REQ-4: discount from 0 to 50 percent (both included)
    public void applyDiscount(int percent) {
        if (percent < 0 || percent > 50) {
            throw new IllegalArgumentException("Discount must be between 0 and 50");
        }
        discountPercent = percent;
    }

    // REQ-3: sum of price x quantity, minus the discount
    public double getTotal() {
        double sum = 0;
        for (Map.Entry<String, Integer> e : quantities.entrySet()) {
            sum = sum + prices.get(e.getKey()) * e.getValue();
        }
        return sum * (100 - discountPercent) / 100.0;
    }

    // REQ-6: total quantity of all items
    public int getItemCount() {
        int count = 0;
        for (int q : quantities.values()) {
            count = count + q;
        }
        return count;
    }
}