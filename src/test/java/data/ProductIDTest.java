package data;

import exceptions.InvalidProductIDException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ProductIDTest {
    @Test
    void preservesLeadingZeros() throws InvalidProductIDException {
        ProductID product = new ProductID("001234567890");

        assertEquals("001234567890", product.getProductID());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {
            "12345678901",
            "1234567890123",
            "12345678901A",
            "12345 789012",
            "12345678901!"
    })
    void rejectsInvalidProductID(String code) {
        assertThrows(InvalidProductIDException.class, () -> new ProductID(code));
    }

    @Test
    void sameProductIDsAreEqualAndHaveSameHashCode() throws InvalidProductIDException {
        ProductID first = new ProductID("123456789012");
        ProductID second = new ProductID("123456789012");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void differentProductIDsAreNotEqual() throws InvalidProductIDException {
        ProductID first = new ProductID("123456789012");
        ProductID second = new ProductID("123456789013");

        assertNotEquals(first, second);
    }

    @Test
    void toStringShowsProductID() throws InvalidProductIDException {
        ProductID product = new ProductID("001234567890");

        assertEquals("ProductID{productID='001234567890'}", product.toString());
    }
}
