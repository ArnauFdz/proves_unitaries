package medicalconsultation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IncorrectParametersExceptionTest {

    @Test
    void keepsMessageAndCause() {
        Throwable cause = new IllegalArgumentException("bad value");
        IncorrectParametersException ex = new IncorrectParametersException("invalid param", cause);

        assertEquals("invalid param", ex.getMessage());
        assertSame(cause, ex.getCause());
    }
}
