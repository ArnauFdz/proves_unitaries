package medicalconsultation;

import data.HealthCardID;
import exceptions.InvalidHealthCardIDException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MedicalHistoryTest {
    private HealthCardID cip() throws InvalidHealthCardIDException {
        return new HealthCardID("A123456789012345");
    }

    @Test
    void createsHistoryAndProtectsAnnotations() throws Exception {
        HealthCardID cip = new HealthCardID("ABCD123456789012");
        MedicalHistory mh = new MedicalHistory(cip, 42);
        mh.addMedicalHistoryAnnotations("Alergia conocida");

        assertNotNull(mh.getCip());
        assertEquals(cip.getPersonalID(), mh.getCip().getPersonalID());
        assertEquals(42, mh.getMembShipNumb());
        assertEquals(java.util.List.of("Alergia conocida"), mh.getHistory());
    }

    @Test
    void rejectsInvalidInputsAndChangesDoctor() throws Exception {
        assertThrows(IncorrectParametersException.class, () -> new MedicalHistory(null, 1));
        assertThrows(IncorrectParametersException.class, () -> new MedicalHistory(cip(), 0));
        MedicalHistory history = new MedicalHistory(cip(), 42);
        assertThrows(IncorrectParametersException.class, () -> history.addMedicalHistoryAnnotations(" "));
        assertThrows(IncorrectParametersException.class, () -> history.addMedicalHistoryAnnotations(null));
        assertThrows(IncorrectParametersException.class, () -> history.setNewDoctor(0));
        history.setNewDoctor(43);
        assertEquals(43, history.getMembShipNumb());
    }
}
