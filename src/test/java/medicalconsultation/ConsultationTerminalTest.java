package medicalconsultation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import exceptions.ProceduralException;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.assertThrows;
import data.ProductID;
import java.time.LocalTime;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.assertThrows;
import data.HealthCardID;
import java.time.LocalTime;
import java.util.Date;
import data.DigitalSignature;
import data.ePrescripCode;
import doubles.healthnationalservice.HealthNationalServiceStub;
import doubles.medicalappointments.SchedulingSpy;
import java.time.LocalDate;
import java.time.ZoneId;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertSame;
import doubles.healthnationalservice.ExpiredPrescriptionStub;
import doubles.healthnationalservice.HistoryConnectionErrorStub;
import doubles.healthnationalservice.InvalidPrescriptionStub;
import doubles.healthnationalservice.NoCurrentPrescriptionStub;
import doubles.healthnationalservice.PrescriptionConnectionErrorStub;
import doubles.healthnationalservice.RegistrationConnectionErrorStub;
import doubles.healthnationalservice.UnknownPatientAtRegistrationStub;
import doubles.healthnationalservice.UnknownPatientStub;
import doubles.healthnationalservice.UnknownPrescriptionPatientStub;
import exceptions.AnyCurrentPrescriptionException;
import exceptions.HealthCardIDException;
import exceptions.IncorrectMedicalPrescriptionException;
import doubles.medicalappointments.InvalidAppointmentStub;
import doubles.medicalappointments.RevisionConnectionErrorStub;
import doubles.medicalappointments.SchedulingUnavailableStub;
import exceptions.BadMedicalAppointmentException;
import java.net.ConnectException;
import exceptions.ProductAlreadyInPrescriptionException;
import exceptions.ProductNotInPrescriptionException;
import exceptions.IncorrectTakingGuidelinesException;
import static org.junit.jupiter.api.Assertions.assertFalse;
import exceptions.IncorrectEndingDateException;
import exceptions.MedicalReportCorruptedException;
import exceptions.eSignatureException;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

class ConsultationTerminalTest {

    private ConsultationTerminal terminal;
    private HealthCardID cip;
    private MedicalHistory history;
    private MedicalPrescription current;
    private MedicalPrescription registered;
    private HealthNationalServiceStub hns;
    private SchedulingSpy scheduling;
    private DigitalSignature signature;

    private void prepareRevision() throws Exception {
        cip = new HealthCardID("ABCD123456789012");

        history = new MedicalHistory(cip, 12345);

        current = new MedicalPrescription(cip, 12345, "Diabetes");

        registered = new MedicalPrescription(cip, 12345, "Diabetes");

        registered.setPrescCode(new ePrescripCode("RX12345678"));

        hns = new HealthNationalServiceStub(history, current, registered);

        scheduling = new SchedulingSpy();

        signature = new DigitalSignature(new byte[]{1, 2, 3, 4});

        terminal = new ConsultationTerminal();

        terminal.setHealthNationalService(hns);
        terminal.setMedicalAppointmentsScheduling(scheduling);
        terminal.setDoctorSignature(signature);

        terminal.initRevision(cip, "Diabetes");
    }

    private Date futureDate(int days) {
        return Date.from(LocalDate.now().plusDays(days).atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    private void prepareSignedPrescription() throws Exception {prepareRevision();

        terminal.initMedicalPrescriptionEdition();
        terminal.enterTreatmentEndingDate(futureDate(30));
        terminal.finishMedicalPrescriptionEdition();
        terminal.stampeeSignature();
    }

    private void prepareValidatedPrescription() throws Exception {prepareSignedPrescription();
        terminal.sendHistoryAndPrescription();
    }

    private ProductID preparePrescriptionWithMedicine()
            throws Exception {

        prepareRevision();

        terminal.initMedicalPrescriptionEdition();

        ProductID product = new ProductID("123456789012");

        terminal.enterMedicineWithGuidelines(product, new String[]{"AFTERBREAKFAST", "30", "2", "1", "DAY"}, 2);

        return product;
    }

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

    @Test
    void testGetLastDiagnTestWithoutRevision() {
        ConsultationTerminal terminal = new ConsultationTerminal();

        assertThrows(ProceduralException.class,
                () -> terminal.getLastDiagnTest());
    }

    @Test
    void testEnterDiagnTestAssessWithoutRevision() {
        ConsultationTerminal terminal = new ConsultationTerminal();

        assertThrows(ProceduralException.class,
                () -> terminal.enterDiagnTestAssess("Normal results"));
    }

    @Test
    void testEnterMedicalAssessWithoutEdition() {
        ConsultationTerminal terminal = new ConsultationTerminal();

        assertThrows(ProceduralException.class,
                () -> terminal.enterMedicalAssessInHistory("Stable patient"));
    }

    @Test
    void testAddMedicineWithoutEdition() throws Exception {
        ConsultationTerminal terminal = new ConsultationTerminal();
        ProductID product = new ProductID("123456789012");

        String[] guidelines = {
                "AFTERBREAKFAST", "30", "2", "1", "DAY"
        };

        assertThrows(ProceduralException.class, () -> terminal.enterMedicineWithGuidelines(product, guidelines, 2));
    }

    @Test
    void testModifyDoseWithoutEdition() throws Exception {
        ConsultationTerminal terminal = new ConsultationTerminal();
        ProductID product = new ProductID("123456789012");

        assertThrows(ProceduralException.class, () -> terminal.modifyDoseInLine(product, 5f));
    }

    @Test
    void testRemoveLineWithoutEdition() throws Exception {
        ConsultationTerminal terminal = new ConsultationTerminal();
        ProductID product = new ProductID("123456789012");

        assertThrows(ProceduralException.class, () -> terminal.removeLine(product));
    }

    @Test
    void testConfirmDecisionWithoutEdition() {
        ConsultationTerminal terminal = new ConsultationTerminal();

        assertThrows(ProceduralException.class, () -> terminal.confirmDecision('y'));
    }

    @Test
    void testSignatureWithoutEdition() {
        ConsultationTerminal terminal = new ConsultationTerminal();

        assertThrows(ProceduralException.class, () -> terminal.stampeeSignature());
    }

    @Test
    void testAccessMedicalSchedulingWithoutValidation() {
        ConsultationTerminal terminal = new ConsultationTerminal();

        assertThrows(ProceduralException.class, () -> terminal.accessMedicalScheduling());
    }

    @Test
    void testSetNextRevisionWithoutScheduling() throws Exception {
        ConsultationTerminal terminal = new ConsultationTerminal();
        HealthCardID cip = new HealthCardID("ABCD123456789012");

        Date date = new Date(System.currentTimeMillis() + 86400000L);

        assertThrows(ProceduralException.class, () -> terminal.setNextRevision(date, LocalTime.of(10, 30), 12345, cip, "Diabetes"));
    }

    @Test
    void testInitRevisionAndDiagnosticAssessment() throws Exception {
        prepareRevision();

        terminal.enterDiagnTestAssess("Normal results");

        assertTrue(history.getHistory().contains("Normal results"));
    }

    @Test
    void testMedicalAssessmentDuringEdition() throws Exception {
        prepareRevision();

        terminal.initMedicalPrescriptionEdition();
        terminal.enterMedicalAssessInHistory("Stable patient");

        assertTrue(history.getHistory().contains("Stable patient"));
    }

    @Test
    void testEnterMedicineDuringEdition() throws Exception {
        prepareRevision();

        terminal.initMedicalPrescriptionEdition();

        ProductID product = new ProductID("123456789012");

        String[] guidelines = {"AFTERBREAKFAST", "30", "2", "1", "DAY"
        };

        terminal.enterMedicineWithGuidelines(product, guidelines, 2);

        assertTrue(current.containsProduct(product));
        assertEquals(2, current.getLine(product).getQuantity());
    }

    @Test
    void testEstablishTreatmentPeriod() throws Exception {
        prepareRevision();

        terminal.initMedicalPrescriptionEdition();

        Date endingDate = futureDate(30);

        terminal.enterTreatmentEndingDate(endingDate);

        assertEquals(endingDate, current.getEndDate());

        assertEquals(LocalDate.now(), current.getPrescDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
    }

    @Test
    void testStampElectronicSignature() throws Exception {
        prepareSignedPrescription();

        assertEquals(signature, current.getESign());
    }

    @Test
    void testSendHistoryAndPrescription() throws Exception {
        prepareSignedPrescription();

        MedicalPrescription result = terminal.sendHistoryAndPrescription();

        assertSame(registered, result);

        assertEquals(new ePrescripCode("RX12345678"), result.getPrescCode());

        assertEquals(cip, hns.getSentCip());
        assertSame(history, hns.getSentHistory());
        assertEquals("Diabetes", hns.getSentIllness());
        assertSame(current, hns.getSentPrescription());
    }

    @Test
    void testScheduleNextRevision() throws Exception {
        prepareValidatedPrescription();

        terminal.accessMedicalScheduling();

        assertTrue(scheduling.wasAccessed());

        Date date = futureDate(30);
        LocalTime time = LocalTime.of(10, 30);

        terminal.setNextRevision(date, time, 12345, cip, "Diabetes");

        assertEquals(date, scheduling.getDate());
        assertEquals(time, scheduling.getTime());
        assertEquals(12345, scheduling.getDoctorNumber());
        assertEquals(cip, scheduling.getCip());
        assertEquals("Diabetes", scheduling.getIllness());
    }

    @Test
    void testInitRevisionHistoryConnectionError() throws Exception {
        ConsultationTerminal terminal = new ConsultationTerminal();
        HealthCardID cip = new HealthCardID("ABCD123456789012");

        terminal.setHealthNationalService(new HistoryConnectionErrorStub());

        assertThrows(ConnectException.class, () -> terminal.initRevision(cip, "Diabetes"));
    }

    @Test
    void testInitRevisionUnknownPatient() throws Exception {
        ConsultationTerminal terminal = new ConsultationTerminal();
        HealthCardID cip = new HealthCardID("ABCD123456789012");

        terminal.setHealthNationalService(new UnknownPatientStub());

        assertThrows(HealthCardIDException.class, () -> terminal.initRevision(cip, "Diabetes"));
    }

    @Test
    void testInitRevisionNoCurrentPrescription() throws Exception {
        ConsultationTerminal terminal = new ConsultationTerminal();
        HealthCardID cip = new HealthCardID("ABCD123456789012");
        MedicalHistory history = new MedicalHistory(cip, 12345);

        terminal.setHealthNationalService(new NoCurrentPrescriptionStub(history));

        assertThrows(AnyCurrentPrescriptionException.class, () -> terminal.initRevision(cip, "Diabetes"));
    }

    @Test
    void testInitRevisionPrescriptionConnectionError() throws Exception {
        ConsultationTerminal terminal = new ConsultationTerminal();
        HealthCardID cip = new HealthCardID("ABCD123456789012");
        MedicalHistory history = new MedicalHistory(cip, 12345);

        terminal.setHealthNationalService(new PrescriptionConnectionErrorStub(history));

        assertThrows(ConnectException.class, () -> terminal.initRevision(cip, "Diabetes"));

        assertThrows(ProceduralException.class, () -> terminal.enterDiagnTestAssess("Assessment"));
    }

    @Test
    void testInitRevisionUnknownPrescriptionPatient() throws Exception {
        ConsultationTerminal terminal = new ConsultationTerminal();
        HealthCardID cip = new HealthCardID("ABCD123456789012");
        MedicalHistory history = new MedicalHistory(cip, 12345);

        terminal.setHealthNationalService(new UnknownPrescriptionPatientStub(history));

        assertThrows(HealthCardIDException.class, () -> terminal.initRevision(cip, "Diabetes"));
    }

    @Test
    void testRegistrationInvalidPrescription() throws Exception {
        prepareSignedPrescription();

        terminal.setHealthNationalService(new InvalidPrescriptionStub(history, current));

        assertThrows(IncorrectMedicalPrescriptionException.class, () -> terminal.sendHistoryAndPrescription());
    }

    @Test
    void testRegistrationExpiredPrescription() throws Exception {
        prepareSignedPrescription();

        terminal.setHealthNationalService(new ExpiredPrescriptionStub(history, current));

        assertThrows(AnyCurrentPrescriptionException.class, () -> terminal.sendHistoryAndPrescription());
    }

    @Test
    void testRegistrationUnknownPatient() throws Exception {
        prepareSignedPrescription();

        terminal.setHealthNationalService(new UnknownPatientAtRegistrationStub(history, current));

        assertThrows(HealthCardIDException.class, () -> terminal.sendHistoryAndPrescription());
    }

    @Test
    void testRegistrationConnectionError() throws Exception {
        prepareSignedPrescription();

        terminal.setHealthNationalService(new RegistrationConnectionErrorStub(history, current));

        assertThrows(ConnectException.class, () -> terminal.sendHistoryAndPrescription());

        assertThrows(ProceduralException.class, () -> terminal.accessMedicalScheduling());

        terminal.setHealthNationalService(hns);

        assertSame(registered, terminal.sendHistoryAndPrescription());
    }

    @Test
    void testAccessMedicalSchedulingConnectionError() throws Exception {
        prepareValidatedPrescription();

        terminal.setMedicalAppointmentsScheduling(new SchedulingUnavailableStub());

        assertThrows(ConnectException.class, () -> terminal.accessMedicalScheduling());

        assertThrows(ProceduralException.class, () -> terminal.setNextRevision(futureDate(30), LocalTime.of(10, 30), 12345, cip, "Diabetes"));
    }

    @Test
    void testSetNextRevisionConnectionError() throws Exception {
        prepareValidatedPrescription();

        terminal.setMedicalAppointmentsScheduling(new RevisionConnectionErrorStub());

        terminal.accessMedicalScheduling();

        assertThrows(ConnectException.class, () -> terminal.setNextRevision(futureDate(30), LocalTime.of(10, 30), 12345, cip, "Diabetes"));
    }

    @Test
    void testSetNextRevisionInvalidAppointment() throws Exception {
        prepareValidatedPrescription();

        terminal.setMedicalAppointmentsScheduling(new InvalidAppointmentStub());

        terminal.accessMedicalScheduling();

        assertThrows(BadMedicalAppointmentException.class, () -> terminal.setNextRevision(futureDate(30), LocalTime.of(10, 30), 12345, cip, "Diabetes"));

        terminal.setMedicalAppointmentsScheduling(scheduling);

        Date newDate = futureDate(31);
        LocalTime newTime = LocalTime.of(11, 30);

        terminal.setNextRevision(newDate, newTime, 12345, cip, "Diabetes");

        assertEquals(newDate, scheduling.getDate());
        assertEquals(newTime, scheduling.getTime());
    }

    @Test
    void testSignatureBeforeFinishingEdition() throws Exception {
        prepareRevision();

        terminal.initMedicalPrescriptionEdition();
        terminal.enterTreatmentEndingDate(futureDate(30));

        assertThrows(ProceduralException.class, () -> terminal.stampeeSignature());
    }

    @Test
    void testSignatureWithoutTreatmentPeriod() throws Exception {
        prepareRevision();

        terminal.initMedicalPrescriptionEdition();
        terminal.finishMedicalPrescriptionEdition();

        assertThrows(ProceduralException.class, () -> terminal.stampeeSignature());
    }

    @Test
    void testTreatmentPeriodAlreadyEstablished() throws Exception {
        prepareRevision();

        terminal.initMedicalPrescriptionEdition();

        Date originalDate = futureDate(30);

        terminal.enterTreatmentEndingDate(originalDate);

        assertThrows(ProceduralException.class, () -> terminal.enterTreatmentEndingDate(futureDate(60)));

        assertEquals(originalDate, current.getEndDate());
    }

    @Test
    void testSendPrescriptionWithoutSignature() throws Exception {
        prepareRevision();

        terminal.initMedicalPrescriptionEdition();
        terminal.enterTreatmentEndingDate(futureDate(30));
        terminal.finishMedicalPrescriptionEdition();

        assertThrows(ProceduralException.class, () -> terminal.sendHistoryAndPrescription());
    }

    @Test
    void testPrescriptionAlreadyValidated() throws Exception {
        prepareValidatedPrescription();

        assertThrows(ProceduralException.class, () -> terminal.sendHistoryAndPrescription());
    }

    @Test
    void testConfirmDecisionWithoutPendingRemoval() throws Exception {
        prepareRevision();

        terminal.initMedicalPrescriptionEdition();

        assertThrows(ProceduralException.class, () -> terminal.confirmDecision('y'));
    }

    @Test
    void testModifyMedicineDose() throws Exception {
        ProductID product = preparePrescriptionWithMedicine();

        terminal.modifyDoseInLine(product, 4.0f);

        assertEquals(4.0f, current.getLine(product).getTakingGuideline().getPosology().getDose());
    }

    @Test
    void testConfirmMedicineRemoval() throws Exception {
        ProductID product = preparePrescriptionWithMedicine();

        terminal.removeLine(product);

        assertTrue(current.containsProduct(product));

        terminal.confirmDecision('y');

        assertFalse(current.containsProduct(product));
    }

    @Test
    void testCancelMedicineRemoval() throws Exception {
        ProductID product = preparePrescriptionWithMedicine();

        terminal.removeLine(product);
        terminal.confirmDecision('n');

        assertTrue(current.containsProduct(product));
    }

    @Test
    void testEnterDuplicateMedicine() throws Exception {
        ProductID product = preparePrescriptionWithMedicine();

        assertThrows(ProductAlreadyInPrescriptionException.class, () -> terminal.enterMedicineWithGuidelines(product, new String[]{"AFTERBREAKFAST", "30", "2", "1", "DAY"}, 2));

        assertEquals(1, current.getNumberOfLines());
    }

    @Test
    void testOperationsWithNonexistentMedicine() throws Exception {
        prepareRevision();

        terminal.initMedicalPrescriptionEdition();

        ProductID product = new ProductID("123456789012");

        assertThrows(ProductNotInPrescriptionException.class, () -> terminal.modifyDoseInLine(product, 4.0f));

        assertThrows(ProductNotInPrescriptionException.class, () -> terminal.removeLine(product));
    }

    @Test
    void testEnterIncorrectMedicineGuidelines() throws Exception {
        prepareRevision();

        terminal.initMedicalPrescriptionEdition();

        ProductID product = new ProductID("123456789012");

        assertThrows(IncorrectTakingGuidelinesException.class, () -> terminal.enterMedicineWithGuidelines(product, new String[]{"AFTERBREAKFAST", "30", "-2", "1", "DAY"}, 2));

        assertFalse(current.containsProduct(product));
    }

    @Test
    void testPastTreatmentEndingDate() throws Exception {
        prepareRevision();
        terminal.initMedicalPrescriptionEdition();

        assertThrows(IncorrectEndingDateException.class, () -> terminal.enterTreatmentEndingDate(futureDate(-1)));
    }

    @Test
    void testTodayTreatmentEndingDate() throws Exception {
        prepareRevision();
        terminal.initMedicalPrescriptionEdition();

        assertThrows(IncorrectEndingDateException.class, () -> terminal.enterTreatmentEndingDate(futureDate(0)));
    }

    @Test
    void testNullTreatmentEndingDate() throws Exception {
        prepareRevision();
        terminal.initMedicalPrescriptionEdition();

        assertThrows(IncorrectEndingDateException.class, () -> terminal.enterTreatmentEndingDate(null));

        Date validDate = futureDate(30);

        terminal.enterTreatmentEndingDate(validDate);

        assertEquals(validDate, current.getEndDate());
    }

    @Test
    void testGetLastDiagnosticTest() throws Exception {
        prepareRevision();

        MedicalReport report = new MedicalReport(cip, "Technician", 12345, "Diabetes");

        report.setResultsAssesm("Normal results");
        report.setResultsGraphic("Normal graphic");
        report.setOtherObserv("No observations");

        terminal.setMedicalReport(report);
        terminal.getLastDiagnTest();
    }

    @Test
    void testMissingMedicalReport() throws Exception {
        prepareRevision();

        assertThrows(MedicalReportCorruptedException.class, () -> terminal.getLastDiagnTest());
    }

    @Test
    void testMedicalReportFromAnotherPatient() throws Exception {
        prepareRevision();

        HealthCardID anotherCip = new HealthCardID("EFGH123456789012");

        MedicalReport report = new MedicalReport(anotherCip, "Technician", 12345, "Diabetes");

        terminal.setMedicalReport(report);

        assertThrows(MedicalReportCorruptedException.class, () -> terminal.getLastDiagnTest());
    }

    @Test
    void testMissingElectronicSignature() throws Exception {
        prepareRevision();

        terminal.initMedicalPrescriptionEdition();
        terminal.enterTreatmentEndingDate(futureDate(30));
        terminal.finishMedicalPrescriptionEdition();
        terminal.setDoctorSignature(null);

        assertThrows(eSignatureException.class, () -> terminal.stampeeSignature());

        terminal.setDoctorSignature(signature);
        terminal.stampeeSignature();

        assertEquals(signature, current.getESign());
    }

    @Test
    void testFinishRevision() throws Exception {
        prepareValidatedPrescription();

        terminal.accessMedicalScheduling();
        terminal.setNextRevision(futureDate(30), LocalTime.of(10, 30), 12345, cip, "Diabetes");
        terminal.finishRevision();

        assertThrows(ProceduralException.class, () -> terminal.enterDiagnTestAssess("Assessment"));
        assertThrows(ProceduralException.class, () -> terminal.accessMedicalScheduling());

        terminal.initRevision(cip, "Diabetes");
        terminal.enterDiagnTestAssess("New revision");

        assertTrue(history.getHistory().contains("New revision"));
    }

    @Test
    void testTooCloseTreatmentEndingDate() throws Exception {
        prepareRevision();
        terminal.initMedicalPrescriptionEdition();

        assertThrows(IncorrectEndingDateException.class, () -> terminal.enterTreatmentEndingDate(futureDate(1)));
    }

    @Test
    void testMinimumValidTreatmentEndingDate() throws Exception {
        prepareRevision();
        terminal.initMedicalPrescriptionEdition();

        Date endingDate = futureDate(2);

        terminal.enterTreatmentEndingDate(endingDate);

        assertEquals(endingDate, current.getEndDate());
    }

    @Test
    void testMedicalReportFromAnotherIllness() throws Exception {
        prepareRevision();

        MedicalReport report = new MedicalReport(cip, "Technician", 12345, "Asthma");

        terminal.setMedicalReport(report);

        assertThrows(MedicalReportCorruptedException.class, () -> terminal.getLastDiagnTest());
    }

    @Test
    void testDisplayMedicalHistory() throws Exception {
        prepareRevision();

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;

        try {
            System.setOut(new PrintStream(output));

            terminal.enterDiagnTestAssess("Patient improving");

            assertTrue(output.toString().contains("Medical history"));
            assertTrue(output.toString().contains("Patient improving"));
        } finally {
            System.setOut(original);
        }
    }

    @Test
    void testDisplayMedicalPrescription() throws Exception {
        prepareRevision();
        terminal.initMedicalPrescriptionEdition();

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;

        try {
            System.setOut(new PrintStream(output));

            terminal.enterMedicineWithGuidelines(new ProductID("123456789012"), new String[]{"AFTERBREAKFAST", "30", "2", "1", "DAY"}, 2);

            assertTrue(output.toString().contains("Medical prescription"));
            assertTrue(output.toString().contains("123456789012"));
            assertTrue(output.toString().contains("Dose: 2.0"));
        } finally {
            System.setOut(original);
        }
    }

    @Test
    void testDisplayValidatedPrescription() throws Exception {
        prepareSignedPrescription();

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;

        try {
            System.setOut(new PrintStream(output));

            terminal.sendHistoryAndPrescription();

            assertTrue(output.toString().contains("Medical prescription"));
            assertTrue(output.toString().contains("RX12345678"));
        } finally {
            System.setOut(original);
        }
    }
}
