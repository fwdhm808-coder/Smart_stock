package core.operations;

import core.models.*;
import core.validation.InventoryValidator;

import java.util.ArrayList;
import java.util.List;

public class InventoryService {

    public StockTransaction addStock(Product product, int quantity, int userId, String notes) {
        InventoryValidator.validateProduct(product);
        InventoryValidator.validateQuantity(quantity);

        int updatedQuantity = product.getCurrentQuantity() + quantity;
        product.setCurrentQuantity(updatedQuantity);

        return new StockTransaction(
                product.getId(),
                userId,
                TransactionType.STOCK_IN,
                quantity,
                product.getCostPrice(),
                notes
        );
    }

    public StockTransaction deductStock(Product product, int quantity, int userId, String notes) {
        InventoryValidator.validateStockDeduction(product, quantity);

        int updatedQuantity = product.getCurrentQuantity() - quantity;
        product.setCurrentQuantity(updatedQuantity);

        return new StockTransaction(
                product.getId(),
                userId,
                TransactionType.STOCK_OUT,
                quantity,
                product.getSellingPrice(),
                notes
        );
    }

    public StockAlert checkStockAlert(Product product) {
        if (product == null) {
            return null;
        }

        if (product.getCurrentQuantity() <= 0) {
            return new StockAlert(
                    product.getId(),
                    product.getName(),
                    product.getCurrentQuantity(),
                    product.getMinThreshold(),
                    AlertType.OUT_OF_STOCK
            );
        } else if (product.getCurrentQuantity() <= product.getMinThreshold()) {
            return new StockAlert(
                    product.getId(),
                    product.getName(),
                    product.getCurrentQuantity(),
                    product.getMinThreshold(),
                    AlertType.LOW_STOCK
            );
        }

        return null;
    }

    public List<StockAlert> scanForAlerts(List<Product> products) {
        List<StockAlert> alerts = new ArrayList<>();
        if (products == null) {
            return alerts;
        }

        for (Product product : products) {
            StockAlert alert = checkStockAlert(product);
            if (alert != null) {
                alerts.add(alert);
            }
        }
        return alerts;
    }

    public double calculateTotalCostValue(List<Product> products) {
        if (products == null) {
            return 0.0;
        }

        double total = 0.0;
        for (Product product : products) {
            total += product.getCurrentQuantity() * product.getCostPrice();
        }
        return total;
    }

    public double calculateTotalSellingValue(List<Product> products) {
        if (products == null) {
            return 0.0;
        }

        double total = 0.0;
        for (Product product : products) {
            total += product.getCurrentQuantity() * product.getSellingPrice();
        }
        return total;
    }

    public InventoryFinancialSummary generateFinancialSummary(List<Product> products) {
        if (products == null) {
            return new InventoryFinancialSummary(0, 0, 0.0, 0.0, 0.0, 0, 0);
        }

        int totalProducts = products.size();
        int totalUnits = 0;
        double totalCost = 0.0;
        double totalSelling = 0.0;
        int lowStockCount = 0;
        int outOfStockCount = 0;

        for (Product product : products) {
            totalUnits += product.getCurrentQuantity();
            totalCost += product.getCurrentQuantity() * product.getCostPrice();
            totalSelling += product.getCurrentQuantity() * product.getSellingPrice();

            if (product.getCurrentQuantity() <= 0) {
                outOfStockCount++;
            } else if (product.isLowStock()) {
                lowStockCount++;
            }
        }

        double potentialProfit = totalSelling - totalCost;

        return new InventoryFinancialSummary(
                totalProducts,
                totalUnits,
                totalCost,
                totalSelling,
                potentialProfit,
                lowStockCount,
                outOfStockCount
        );
    }
}
