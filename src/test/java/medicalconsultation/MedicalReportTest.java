package medicalconsultation;

import data.HealthCardID;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MedicalReportTest {

    @Test
    void createsValidReportAndSetsOptionalFields() throws Exception {
        HealthCardID cip = new HealthCardID("ABCD123456789012");
        MedicalReport report = new MedicalReport(cip, "Dra. Lopez", 1045, "Gripe");

        assertNull(report.getResultsAssesm());
        assertNull(report.getResultsGraphic());
        assertNull(report.getOtherObserv());

        report.setResultsAssesm("Estable");
        report.setResultsGraphic("Normal");
        report.setOtherObserv("Reposo 3 dias");

        assertEquals(cip, report.getCip());
        assertEquals("Dra. Lopez", report.getNameTech());
        assertEquals(1045, report.getMembShipNumb());
        assertEquals("Gripe", report.getIllness());
        assertEquals("Estable", report.getResultsAssesm());
        assertEquals("Normal", report.getResultsGraphic());
        assertEquals("Reposo 3 dias", report.getOtherObserv());
    }

    @Test
    void supportsEqualsAndHashCode() throws Exception {
        HealthCardID cip = new HealthCardID("ABCD123456789012");
        MedicalReport r1 = new MedicalReport(cip, "Dra. Lopez", 1045, "Gripe");
        MedicalReport r2 = new MedicalReport(cip, "Dra. Lopez", 1045, "Gripe");

        r1.setOtherObserv("Nota");
        r2.setOtherObserv("Nota");

        assertEquals(r1, r2);
        assertEquals(r1.hashCode(), r2.hashCode());

        r2.setResultsAssesm("Cambio");
        assertNotEquals(r1, r2);
    }

    @Test
    void rejectsInvalidConstructorParams() throws Exception {
        HealthCardID cip = new HealthCardID("ABCD123456789012");

        assertThrows(IncorrectParametersException.class,
                () -> new MedicalReport(null, "Dra. Lopez", 1045, "Gripe"));
        assertThrows(IncorrectParametersException.class,
                () -> new MedicalReport(cip, null, 1045, "Gripe"));
        assertThrows(IncorrectParametersException.class,
                () -> new MedicalReport(cip, "   ", 1045, "Gripe"));
        assertThrows(IncorrectParametersException.class,
                () -> new MedicalReport(cip, "Dra. Lopez", 0, "Gripe"));
        assertThrows(IncorrectParametersException.class,
                () -> new MedicalReport(cip, "Dra. Lopez", -3, "Gripe"));
        assertThrows(IncorrectParametersException.class,
                () -> new MedicalReport(cip, "Dra. Lopez", 1045, null));
        assertThrows(IncorrectParametersException.class,
                () -> new MedicalReport(cip, "Dra. Lopez", 1045, ""));
    }
}