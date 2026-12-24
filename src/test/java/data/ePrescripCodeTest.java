package data;

import exceptions.InvalidEPrescripCodeException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ePrescripCodeTest {
    @Test
    void returnsTheOriginalPrescriptionCode() throws InvalidEPrescripCodeException {
        ePrescripCode code = new ePrescripCode("RX00001234");

        assertEquals("RX00001234", code.getPrescripCode());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {
            "RX1234567",
            "RX123456789",
            "AB12345678",
            "rx12345678",
            "RX1234567A",
            "RX1234 678"
    })
    void rejectsInvalidPrescriptionCode(String code) {
        assertThrows(InvalidEPrescripCodeException.class, () -> new ePrescripCode(code));
    }

    @Test
    void sameCodesAreEqualAndHaveSameHashCode() throws InvalidEPrescripCodeException {
        ePrescripCode first = new ePrescripCode("RX12345678");
        ePrescripCode second = new ePrescripCode("RX12345678");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void differentCodesAreNotEqual() throws InvalidEPrescripCodeException {
        ePrescripCode first = new ePrescripCode("RX12345678");
        ePrescripCode second = new ePrescripCode("RX12345679");

        assertNotEquals(first, second);
    }

    @Test
    void toStringShowsPrescriptionCode() throws InvalidEPrescripCodeException {
        ePrescripCode code = new ePrescripCode("RX00001234");

        assertEquals("ePrescripCode{prescripCode='RX00001234'}", code.toString());
    }
}
