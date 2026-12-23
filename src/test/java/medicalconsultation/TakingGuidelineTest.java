package medicalconsultation;

import exceptions.IncorrectParametersException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TakingGuidelineTest {

    @Test
    void createsValidGuidelineAndUpdatesInstructions() throws IncorrectParametersException {
        TakingGuideline g = new TakingGuideline(
                dayMoment.AFTERBREAKFAST, 7f, 1f, 1f, FqUnit.DAY, "Con agua"
        );

        assertEquals(dayMoment.AFTERBREAKFAST, g.getdMoment());
        assertEquals(7f, g.getDuration());
        assertEquals(1f, g.getPosology().getDose());
        assertEquals("Con agua", g.getInstructions());

        g.setInstructions("Con comida");
        assertEquals("Con comida", g.getInstructions());
    }

    @Test
    void rejectsInvalidParameters() {
        assertThrows(IncorrectParametersException.class,
                () -> new TakingGuideline(null, 7f, 1f, 1f, FqUnit.DAY, "ok"));
        assertThrows(IncorrectParametersException.class,
                () -> new TakingGuideline(dayMoment.DURINGLUNCH, 0f, 1f, 1f, FqUnit.DAY, "ok"));
        assertThrows(IncorrectParametersException.class,
                () -> new TakingGuideline(dayMoment.DURINGLUNCH, 7f, -1f, 1f, FqUnit.DAY, "ok"));
    }
}