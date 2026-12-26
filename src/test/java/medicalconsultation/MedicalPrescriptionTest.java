package medicalconsultation;

import data.HealthCardID;
import org.junit.jupiter.api.Test;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.assertEquals;
import data.ePrescripCode;
import data.DigitalSignature;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import data.ProductID;
import exceptions.ProductAlreadyInPrescriptionException;
import exceptions.ProductNotInPrescriptionException;
import exceptions.IncorrectTakingGuidelinesException;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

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

    @Test
    void testNullHealthCardID() {
        assertThrows(IncorrectParametersException.class, () ->
                new MedicalPrescription(null, 12345, "Diabetes"));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -12345})
    void testInvalidMembershipNumber(int membershipNumber)
            throws Exception {

        HealthCardID cip = new HealthCardID("ABCD123456789012");

        assertThrows(IncorrectParametersException.class, () ->
                new MedicalPrescription(cip, membershipNumber, "Diabetes"));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void testInvalidIllness(String illness) throws Exception {

        HealthCardID cip = new HealthCardID("ABCD123456789012");

        assertThrows(IncorrectParametersException.class, () ->
                new MedicalPrescription(cip, 12345, illness));
    }

    private MedicalPrescription createPrescription() throws Exception {
        HealthCardID cip = new HealthCardID("ABCD123456789012");
        return new MedicalPrescription(cip, 12345, "Diabetes");
    }

    private String[] validGuidelines() {
        return new String[]{
                "AFTERBREAKFAST", "30", "2", "1", "DAY", "Take with water"
        };
    }

    @Test
    void testAddLine() throws Exception {
        MedicalPrescription prescription = createPrescription();
        ProductID product = new ProductID("123456789012");

        prescription.addLine(product, validGuidelines(), 2);

        assertEquals(1, prescription.getNumberOfLines());
        assertTrue(prescription.containsProduct(product));

        PrescriptionLine line = prescription.getLine(product);

        assertEquals(2, line.getQuantity());
        assertEquals(dayMoment.AFTERBREAKFAST,
                line.getTakingGuideline().getdMoment());
        assertEquals(30f, line.getTakingGuideline().getDuration());
        assertEquals(2f, line.getTakingGuideline().getPosology().getDose());
        assertEquals(1f, line.getTakingGuideline().getPosology().getFreq());
        assertEquals(FqUnit.DAY,
                line.getTakingGuideline().getPosology().getFreqUnit());
        assertEquals("Take with water",
                line.getTakingGuideline().getInstructions());
    }

    @Test
    void testAddDuplicateProduct() throws Exception {
        MedicalPrescription prescription = createPrescription();
        ProductID product = new ProductID("123456789012");

        prescription.addLine(product, validGuidelines(), 2);

        assertThrows(ProductAlreadyInPrescriptionException.class,
                () -> prescription.addLine(
                        new ProductID("123456789012"),
                        validGuidelines(), 3));

        assertEquals(1, prescription.getNumberOfLines());
        assertEquals(2, prescription.getLine(product).getQuantity());
    }

    @Test
    void testAddLineWithIncompleteGuidelines() throws Exception {
        MedicalPrescription prescription = createPrescription();
        ProductID product = new ProductID("123456789012");

        String[] incomplete = {"AFTERBREAKFAST", "30"};

        assertThrows(IncorrectTakingGuidelinesException.class, () -> prescription.addLine(product, incomplete, 2));

        assertEquals(0, prescription.getNumberOfLines());
    }

    @Test
    void testAddLineWithInvalidDose() throws Exception {
        MedicalPrescription prescription = createPrescription();
        ProductID product = new ProductID("123456789012");

        String[] guidelines = validGuidelines();
        guidelines[2] = "-2";

        assertThrows(IncorrectTakingGuidelinesException.class, () -> prescription.addLine(product, guidelines, 2));

        assertEquals(0, prescription.getNumberOfLines());
    }

    @Test
    void testAddLineWithInvalidQuantity() throws Exception {
        MedicalPrescription prescription = createPrescription();
        ProductID product = new ProductID("123456789012");

        assertThrows(IncorrectTakingGuidelinesException.class, () -> prescription.addLine(product, validGuidelines(), 0));

        assertEquals(0, prescription.getNumberOfLines());
    }

    @Test
    void testModifyDoseInLine() throws Exception {
        MedicalPrescription prescription = createPrescription();
        ProductID product = new ProductID("123456789012");

        prescription.addLine(product, validGuidelines(), 2);
        prescription.modifyDoseInLine(product, 5f);

        assertEquals(5f, prescription.getLine(product).getTakingGuideline().getPosology().getDose());
    }

    @Test
    void testModifyDoseOfNonexistentProduct() throws Exception {
        MedicalPrescription prescription = createPrescription();
        ProductID product = new ProductID("123456789012");

        assertThrows(ProductNotInPrescriptionException.class, () -> prescription.modifyDoseInLine(product, 5f));
    }

    @Test
    void testModifyDoseWithInvalidValue() throws Exception {
        MedicalPrescription prescription = createPrescription();
        ProductID product = new ProductID("123456789012");

        prescription.addLine(product, validGuidelines(), 2);

        assertThrows(IllegalArgumentException.class, () -> prescription.modifyDoseInLine(product, -5f));

        assertEquals(2f, prescription.getLine(product)
                .getTakingGuideline().getPosology().getDose());
    }

    @Test
    void testRemoveLine() throws Exception {
        MedicalPrescription prescription = createPrescription();
        ProductID product = new ProductID("123456789012");

        prescription.addLine(product, validGuidelines(), 2);
        prescription.removeLine(product);

        assertFalse(prescription.containsProduct(product));
        assertEquals(0, prescription.getNumberOfLines());
    }

    @Test
    void testRemoveNonexistentProduct() throws Exception {
        MedicalPrescription prescription = createPrescription();
        ProductID product = new ProductID("123456789012");

        assertThrows(ProductNotInPrescriptionException.class, () -> prescription.removeLine(product));
    }

}


