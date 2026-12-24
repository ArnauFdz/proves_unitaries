package data;

import exceptions.InvalidProductIDException;

public final class ProductID {
    private final String productID;

    public ProductID(String code) throws InvalidProductIDException {
        if (code == null) {
            throw new InvalidProductIDException("Product ID cannot be null");
        }
        if (!code.matches("[0-9]{12}")) {
            throw new InvalidProductIDException("Product ID must contain exactly 12 digits");
        }
        this.productID = code;
    }

    public String getProductID() {
        return productID;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;

        ProductID product = (ProductID) other;
        return productID.equals(product.productID);
    }

    @Override
    public int hashCode() {
        return productID.hashCode();
    }

    @Override
    public String toString() {
        return "ProductID{productID='" + productID + "'}";
    }
}
