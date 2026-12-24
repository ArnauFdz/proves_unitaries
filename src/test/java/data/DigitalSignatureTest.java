package data;

import exceptions.InvalidDigitalSignatureException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DigitalSignatureTest {
    @Test
    void rejectsNullSignature() {
        assertThrows(InvalidDigitalSignatureException.class, () -> new DigitalSignature(null));
    }

    @Test
    void rejectsEmptySignature() {
        assertThrows(InvalidDigitalSignatureException.class, () -> new DigitalSignature(new byte[0]));
    }

    @Test
    void keepsOriginalBytesWhenInputChanges() throws InvalidDigitalSignatureException {
        byte[] bytes = {1, 2, 3};
        DigitalSignature signature = new DigitalSignature(bytes);

        bytes[0] = 9;

        assertArrayEquals(new byte[]{1, 2, 3}, signature.getSignature());
    }

    @Test
    void changingReturnedBytesDoesNotModifySignature() throws InvalidDigitalSignatureException {
        DigitalSignature signature = new DigitalSignature(new byte[]{1, 2, 3});

        byte[] copy = signature.getSignature();
        copy[0] = 9;

        assertArrayEquals(new byte[]{1, 2, 3}, signature.getSignature());
    }

    @Test
    void sameBytesGiveEqualSignaturesAndSameHashCode() throws InvalidDigitalSignatureException {
        DigitalSignature first = new DigitalSignature(new byte[]{0, -1, 2});
        DigitalSignature second = new DigitalSignature(new byte[]{0, -1, 2});

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void differentBytesGiveDifferentSignatures() throws InvalidDigitalSignatureException {
        DigitalSignature first = new DigitalSignature(new byte[]{1, 2});
        DigitalSignature second = new DigitalSignature(new byte[]{2, 1});

        assertNotEquals(first, second);
    }

    @Test
    void toStringShowsOnlyLength() throws InvalidDigitalSignatureException {
        DigitalSignature signature = new DigitalSignature(new byte[]{1, 2, 3});

        assertEquals("DigitalSignature{length=3}", signature.toString());
    }
}
