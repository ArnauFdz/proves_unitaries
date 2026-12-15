package data;

import exceptions.InvalidHealthCardIDException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class HealthCardIDTest {
    @Test
    void returnsTheOriginalCodeForAValidCip() throws InvalidHealthCardIDException {
        String code = "ABCD123456789012";

        HealthCardID card = new HealthCardID(code);

        assertEquals(code, card.getPersonalID());
    }

    @Test
    void rejectsNullCip() {
        assertThrows(InvalidHealthCardIDException.class, () -> new HealthCardID(null));
    }
}
