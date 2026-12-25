package medicalconsultation;

import data.HealthCardID;
import org.junit.jupiter.api.Test;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.assertEquals;
import data.ePrescripCode;
import data.DigitalSignature;

class MedicalPrescriptionTest {

    @Test
    void testConstructor() throws Exception {

        HealthCardID cip = new HealthCardID("ABCD123456789012");

        MedicalPrescription prescription =
                new MedicalPrescription(cip, 12345, "Diabetes");

        assertEquals(cip, prescription.getCip());
        assertEquals(12345, prescription.getMembShipNumb());
        assertEquals("Diabetes", prescription.getIllness());
    }
    @Test
    void testPrescDate() throws Exception {
        HealthCardID cip = new HealthCardID("ABCD123456789012");

        MedicalPrescription prescription =
                new MedicalPrescription(cip, 12345, "Diabetes");

        Date date = new Date();

        prescription.setPrescDate(date);

        assertEquals(date, prescription.getPrescDate());
    }

    @Test
    void testEndDate() throws Exception {
        HealthCardID cip = new HealthCardID("ABCD123456789012");

        MedicalPrescription prescription =
                new MedicalPrescription(cip, 12345, "Diabetes");

        Date date = new Date();

        prescription.setEndDate(date);

        assertEquals(date, prescription.getEndDate());
    }

    @Test
    void testEndDateDefensiveCopy() throws Exception {
        HealthCardID cip = new HealthCardID("ABCD123456789012");

        MedicalPrescription prescription =
                new MedicalPrescription(cip, 12345, "Diabetes");

        Date date = new Date(1000000L);

        prescription.setEndDate(date);

        date.setTime(2000000L);

        assertEquals(new Date(1000000L), prescription.getEndDate());

        Date returnedDate = prescription.getEndDate();
        returnedDate.setTime(3000000L);

        assertEquals(new Date(1000000L), prescription.getEndDate());
    }

    @Test
    void testPrescDateDefensiveCopy() throws Exception {
        HealthCardID cip = new HealthCardID("ABCD123456789012");

        MedicalPrescription prescription =
                new MedicalPrescription(cip, 12345, "Diabetes");

        Date date = new Date(1000000L);

        prescription.setPrescDate(date);

        date.setTime(2000000L);

        assertEquals(new Date(1000000L), prescription.getPrescDate());

        Date returnedDate = prescription.getPrescDate();
        returnedDate.setTime(3000000L);

        assertEquals(new Date(1000000L), prescription.getPrescDate());
    }

    @Test
    void testPrescCode() throws Exception {
        HealthCardID cip = new HealthCardID("ABCD123456789012");
        MedicalPrescription prescription = new MedicalPrescription(cip, 12345, "Diabetes");

        ePrescripCode code = new ePrescripCode("RX12345678");

        prescription.setPrescCode(code);

        assertEquals(code, prescription.getPrescCode());
    }

    @Test
    void testESign() throws Exception {
        HealthCardID cip = new HealthCardID("ABCD123456789012");
        MedicalPrescription prescription = new MedicalPrescription(cip, 12345, "Diabetes");

        DigitalSignature signature = new DigitalSignature(new byte[]{1, 2, 3});

        prescription.setESign(signature);

        assertEquals(signature, prescription.getESign());
    }


}


