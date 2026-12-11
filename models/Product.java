package core.models;

public class Product {
    private int id;
    private String skuBarcode;
    private String name;
    private String description;
    private int categoryId;
    private int supplierId;
    private double costPrice;
    private double sellingPrice;
    private int currentQuantity;
    private int minThreshold;

    public Product() {
    }

    public Product(int id, String skuBarcode, String name, String description, int categoryId, int supplierId,
                   double costPrice, double sellingPrice, int currentQuantity, int minThreshold) {
        this.id = id;
        this.skuBarcode = skuBarcode;
        this.name = name;
        this.description = description;
        this.categoryId = categoryId;
        this.supplierId = supplierId;
        this.costPrice = costPrice;
        this.sellingPrice = sellingPrice;
        this.currentQuantity = currentQuantity;
        this.minThreshold = minThreshold;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSkuBarcode() {
        return skuBarcode;
    }

    public void setSkuBarcode(String skuBarcode) {
        this.skuBarcode = skuBarcode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public int getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(int supplierId) {
        this.supplierId = supplierId;
    }

    public double getCostPrice() {
        return costPrice;
    }

    public void setCostPrice(double costPrice) {
        this.costPrice = costPrice;
    }

    public double getSellingPrice() {
        return sellingPrice;
    }

    public void setSellingPrice(double sellingPrice) {
        this.sellingPrice = sellingPrice;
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

    public boolean isLowStock() {
        return this.currentQuantity <= this.minThreshold;
    }

    public boolean isOutOfStock() {
        return this.currentQuantity <= 0;
    }

    public double getProfitMargin() {
        return this.sellingPrice - this.costPrice;
    }
}
