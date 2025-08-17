package com.canteen.model;

public class Order {
    private int id;
    private int userId;
    private int itemId;
    private int quantity;
    private String status;

    public Order() {}
    public Order(int id, int userId, int itemId, int quantity, String status) {
        this.id = id; this.userId = userId; this.itemId = itemId; this.quantity = quantity; this.status = status;
    }
    public int getId(){ return id; }
    public void setId(int id){ this.id = id; }
    public int getUserId(){ return userId; }
    public void setUserId(int userId){ this.userId = userId; }
    public int getItemId(){ return itemId; }
    public void setItemId(int itemId){ this.itemId = itemId; }
    public int getQuantity(){ return quantity; }
    public void setQuantity(int quantity){ this.quantity = quantity; }
    public String getStatus(){ return status; }
    public void setStatus(String status){ this.status = status; }
}
