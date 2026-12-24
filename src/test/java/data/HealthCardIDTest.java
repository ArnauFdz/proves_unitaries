package data;

import exceptions.InvalidHealthCardIDException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class HealthCardIDTest {
    @ParameterizedTest
    @ValueSource(strings = {"ABCD123456789012", "abcd123456789012", "1234567890123456", "ABCDEFGHIJKLMNOP"})
    void returnsTheOriginalCodeForAValidCip(String code) throws InvalidHealthCardIDException {
        HealthCardID card = new HealthCardID(code);

        assertEquals(code, card.getPersonalID());
    }

    @Test
    void rejectsNullCip() {
        assertThrows(InvalidHealthCardIDException.class, () -> new HealthCardID(null));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "",
            "ABCD12345678901",
            "ABCD1234567890123",
            "ABCD1234 6789012",
            "ABCD12345678901!"
    })
    void rejectsMalformedCip(String code) {
        assertThrows(InvalidHealthCardIDException.class, () -> new HealthCardID(code));
    }

    @Test
    void sameCipMeansEqualCardsAndSameHashCode() throws InvalidHealthCardIDException {
        HealthCardID first = new HealthCardID("ABCD123456789012");
        HealthCardID second = new HealthCardID("ABCD123456789012");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void differentCipsAreNotEqual() throws InvalidHealthCardIDException {
        HealthCardID first = new HealthCardID("ABCD123456789012");
        HealthCardID second = new HealthCardID("ABCD123456789013");

        assertNotEquals(first, second);
    }

    @Test
    void toStringShowsPersonalCode() throws InvalidHealthCardIDException {
        HealthCardID card = new HealthCardID("ABCD123456789012");

        assertEquals("HealthCardID{personal code='ABCD123456789012'}", card.toString());
    }
}
