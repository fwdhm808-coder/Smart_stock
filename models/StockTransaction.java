package core.models;

import java.time.LocalDateTime;

public class StockTransaction {
    private int id;
    private int productId;
    private int userId;
    private TransactionType type;
    private int quantity;
    private double unitPrice;
    private LocalDateTime timestamp;
    private String notes;

    public StockTransaction() {
        this.timestamp = LocalDateTime.now();
    }

    public StockTransaction(int productId, int userId, TransactionType type, int quantity,
                            double unitPrice, String notes) {
        this.productId = productId;
        this.userId = userId;
        this.type = type;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.timestamp = LocalDateTime.now();
        this.notes = notes;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public double getTotalAmount() {
        return this.quantity * this.unitPrice;
    }
}
