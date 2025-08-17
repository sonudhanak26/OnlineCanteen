package com.canteen.model;

import java.math.BigDecimal;

public class CartItem {
    private int itemId;
    private String name;
    private BigDecimal price;
    private int quantity;

    public CartItem(int itemId, String name, BigDecimal price, int quantity) {
        this.itemId = itemId; this.name = name; this.price = price; this.quantity = quantity;
    }

    public int getItemId() { return itemId; }
    public String getName() { return name; }
    public BigDecimal getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public BigDecimal getTotal() { return price.multiply(new BigDecimal(quantity)); }
}
