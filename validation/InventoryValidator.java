package core.validation;

import core.exceptions.InsufficientStockException;
import core.exceptions.ValidationException;
import core.models.Product;

public class InventoryValidator {

    public static void validateProduct(Product product) {
        if (product == null) {
            throw new ValidationException("Product cannot be null");
        }
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            throw new ValidationException("Product name cannot be empty");
        }
        if (product.getSkuBarcode() == null || product.getSkuBarcode().trim().isEmpty()) {
            throw new ValidationException("Product SKU/Barcode cannot be empty");
        }
        if (product.getCostPrice() < 0) {
            throw new ValidationException("Cost price cannot be negative");
        }
        if (product.getSellingPrice() < 0) {
            throw new ValidationException("Selling price cannot be negative");
        }
        if (product.getSellingPrice() < product.getCostPrice()) {
            throw new ValidationException("Selling price cannot be less than cost price");
        }
        if (product.getCurrentQuantity() < 0) {
            throw new ValidationException("Current quantity cannot be negative");
        }
        if (product.getMinThreshold() < 0) {
            throw new ValidationException("Minimum threshold cannot be negative");
        }
    }

    public static void validateQuantity(int quantity) {
        if (quantity <= 0) {
            throw new ValidationException("Quantity must be greater than zero");
        }
    }

    public static void validatePrice(double price) {
        if (price < 0) {
            throw new ValidationException("Price cannot be negative");
        }
    }

    public static void validateStockDeduction(Product product, int quantity) {
        if (product == null) {
            throw new ValidationException("Product cannot be null");
        }
        validateQuantity(quantity);
        if (product.getCurrentQuantity() < quantity) {
            throw new InsufficientStockException(
                    "Insufficient stock for product: " + product.getName(),
                    product.getCurrentQuantity(),
                    quantity
            );
        }
    }
}
