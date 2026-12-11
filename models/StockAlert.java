package core.models;

import java.time.LocalDateTime;

public class StockAlert {
    private int id;
    private int productId;
    private String productName;
    private int currentQuantity;
    private int minThreshold;
    private AlertType alertType;
    private boolean isResolved;
    private LocalDateTime createdAt;

    public StockAlert() {
        this.createdAt = LocalDateTime.now();
    }

    public StockAlert(int productId, String productName, int currentQuantity, int minThreshold, AlertType alertType) {
        this.productId = productId;
        this.productName = productName;
        this.currentQuantity = currentQuantity;
        this.minThreshold = minThreshold;
        this.alertType = alertType;
        this.isResolved = false;
        this.createdAt = LocalDateTime.now();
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

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getCurrentQuantity() {
        return currentQuantity;
    }

    public void setCurrentQuantity(int currentQuantity) {
        this.currentQuantity = currentQuantity;
    }

    public int getMinThreshold() {
        return minThreshold;
    }

    public void setMinThreshold(int minThreshold) {
        this.minThreshold = minThreshold;
    }

    public AlertType getAlertType() {
        return alertType;
    }

    public void setAlertType(AlertType alertType) {
        this.alertType = alertType;
    }

    public boolean isResolved() {
        return isResolved;
    }

    public void setResolved(boolean resolved) {
        isResolved = resolved;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
