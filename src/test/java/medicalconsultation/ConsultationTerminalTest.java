package medicalconsultation;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import exceptions.ProceduralException;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ConsultationTerminalTest {

    @Test
    void testConstructor() {
        ConsultationTerminal terminal = new ConsultationTerminal();

        assertNotNull(terminal);
    }

    @Test
    void testEnterTreatmentEndingDateWithoutEdition() {
        ConsultationTerminal terminal = new ConsultationTerminal();

        Date date = new Date();

        assertThrows(ProceduralException.class,
                () -> terminal.enterTreatmentEndingDate(date));
    }

    @Test
    void testEditionWithoutActiveRevision() {
        ConsultationTerminal terminal = new ConsultationTerminal();

        terminal.initMedicalPrescriptionEdition();

        assertThrows(ProceduralException.class,
                () -> terminal.enterTreatmentEndingDate(new Date()));
    }
}
