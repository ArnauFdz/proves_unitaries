package medicalconsultation;

import exceptions.IncorrectParametersException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PosologyTest {

    @Test
    void createsValidPosologyAndEquals() throws IncorrectParametersException {
        Posology p1 = new Posology(1.0f, 8.0f, FqUnit.HOUR);
        Posology p2 = new Posology(1.0f, 8.0f, FqUnit.HOUR);

        assertEquals(1.0f, p1.getDose());
        assertEquals(8.0f, p1.getFreq());
        assertEquals(FqUnit.HOUR, p1.getFreqUnit());
        assertEquals(p1, p2);
        assertEquals(p1.hashCode(), p2.hashCode());
    }

    @Test
    void rejectsInvalidConstructorParams() {
        assertThrows(IncorrectParametersException.class, () -> new Posology(0f, 1f, FqUnit.DAY));
        assertThrows(IncorrectParametersException.class, () -> new Posology(-2f, 1f, FqUnit.DAY));
        assertThrows(IncorrectParametersException.class, () -> new Posology(1f, 0f, FqUnit.DAY));
        assertThrows(IncorrectParametersException.class, () -> new Posology(1f, 1f, null));
    }

    @Test
    void updatesValidSettersAndRejectsInvalid() throws IncorrectParametersException {
        Posology p = new Posology(1f, 1f, FqUnit.DAY);

        p.setDose(2.5f);
        p.setFreq(2f);
        p.setFreqUnit(FqUnit.WEEK);

        assertEquals(2.5f, p.getDose());
        assertEquals(2f, p.getFreq());
        assertEquals(FqUnit.WEEK, p.getFreqUnit());

        assertThrows(IncorrectParametersException.class, () -> p.setDose(-1f));
        assertThrows(IncorrectParametersException.class, () -> p.setFreq(0f));
        assertThrows(IncorrectParametersException.class, () -> p.setFreqUnit(null));
    }
}