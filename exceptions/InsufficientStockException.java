package core.exceptions;

public class InsufficientStockException extends RuntimeException {
    private final int availableQuantity;
    private final int requestedQuantity;

    public InsufficientStockException(String message, int availableQuantity, int requestedQuantity) {
        super(message);
        this.availableQuantity = availableQuantity;
        this.requestedQuantity = requestedQuantity;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    public int getRequestedQuantity() {
        return requestedQuantity;
    }
}
