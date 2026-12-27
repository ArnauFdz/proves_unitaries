package medicalconsultation;
import data.HealthCardID;
import exceptions.ProceduralException;
import exceptions.IncorrectEndingDateException;
import java.util.Date;
import java.time.LocalDate;
import java.time.ZoneId;
import data.ProductID;
import exceptions.ProductAlreadyInPrescriptionException;
import exceptions.ProductNotInPrescriptionException;
import exceptions.IncorrectTakingGuidelinesException;
import exceptions.MedicalReportCorruptedException;
import data.DigitalSignature;
import exceptions.eSignatureException;
import services.MedicalAppointmentsScheduling;
import java.time.LocalTime;
import java.net.ConnectException;
import exceptions.BadMedicalAppointmentException;
import services.HealthNationalService;
import exceptions.HealthCardIDException;
import exceptions.AnyCurrentPrescriptionException;
import exceptions.IncorrectMedicalPrescriptionException;

public class ConsultationTerminal {

    private HealthCardID cip;
    private String illness;
    private MedicalPrescription medicalPrescription;
    private ProductID pendingRemoval;
    private MedicalHistory medicalHistory;
    private MedicalReport medicalReport;
    private DigitalSignature doctorSignature;
    private MedicalAppointmentsScheduling medicalAppointmentsScheduling;
    private HealthNationalService healthNationalService;
    private static final int MIN_TREATMENT_DAYS = 2;
    private enum State {
        IDLE,
        REVISION_STARTED,
        PRESCRIPTION_EDITING,
        PRESCRIPTION_EDITED,
        PRESCRIPTION_SIGNED,
        PRESCRIPTION_VALIDATED,
        SCHEDULING,
        REVISION_SCHEDULED
    }

    private State state = State.IDLE;
    private boolean treatmentPeriodEstablished = false;

    private void checkState(State expectedState)
            throws ProceduralException {

        if (state != expectedState) {
            throw new ProceduralException(
                    "Operation not allowed in the current state");
        }
    }

    public void initMedicalPrescriptionEdition() {
        if (state == State.REVISION_STARTED
                && medicalPrescription != null) {
            state = State.PRESCRIPTION_EDITING;
        }
    }

    public void finishMedicalPrescriptionEdition() {
        if (state == State.PRESCRIPTION_EDITING) {
            state = State.PRESCRIPTION_EDITED;
        }
    }

    public void enterTreatmentEndingDate(Date date)
            throws IncorrectEndingDateException, ProceduralException {

        checkState(State.PRESCRIPTION_EDITING);

        if (treatmentPeriodEstablished) {
            throw new ProceduralException(
                    "Treatment period already established");
        }

        setPrescDateAndEndDate(date);

        treatmentPeriodEstablished = true;
        showMedicalPrescription();
    }

    private void setPrescDateAndEndDate(Date date)
            throws IncorrectEndingDateException {

        Date currentDate = new Date();

        if (date == null) {
            throw new IncorrectEndingDateException(
                    "Ending date cannot be null");
        }

        LocalDate today = currentDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

        LocalDate endingDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

        if (endingDate.isBefore(today.plusDays(MIN_TREATMENT_DAYS))) {
            throw new IncorrectEndingDateException("Invalid treatment ending date");
        }

        medicalPrescription.setPrescDate(currentDate);
        medicalPrescription.setEndDate(date);
    }

    public void finishRevision() {
        cip = null;
        illness = null;
        medicalPrescription = null;
        treatmentPeriodEstablished = false;
        state = State.IDLE;
        pendingRemoval = null;
        medicalHistory = null;
        medicalReport = null;
    }

    public void enterMedicineWithGuidelines(ProductID prodID, String[] instruct, int qt)
            throws ProductAlreadyInPrescriptionException,
            IncorrectTakingGuidelinesException,
            ProceduralException {

        checkState(State.PRESCRIPTION_EDITING);

        createMedPrescriptionLine(prodID, instruct, qt);
        showMedicalPrescription();
    }

    private void createMedPrescriptionLine(ProductID prodID, String[] instruct, int qt)
            throws ProductAlreadyInPrescriptionException,
            IncorrectTakingGuidelinesException {

        medicalPrescription.addLine(prodID, instruct, qt);
    }

    public void modifyDoseInLine(ProductID prodID, float newDose)
            throws ProductNotInPrescriptionException,
            ProceduralException {

        checkState(State.PRESCRIPTION_EDITING);

        medicalPrescription.modifyDoseInLine(prodID, newDose);
        showMedicalPrescription();
    }

    public void removeLine(ProductID prodID)
            throws ProductNotInPrescriptionException,
            ProceduralException {

        checkState(State.PRESCRIPTION_EDITING);

        if (!medicalPrescription.containsProduct(prodID)) {
            throw new ProductNotInPrescriptionException(
                    "Product not in prescription");
        }

        pendingRemoval = prodID;

        System.out.println("Confirm product removal (y/n): " + prodID.getProductID());
    }

    public void confirmDecision(char y)
            throws ProceduralException,
            ProductNotInPrescriptionException {

        checkState(State.PRESCRIPTION_EDITING);

        if (pendingRemoval == null) {
            throw new ProceduralException(
                    "No product pending removal");
        }

        if (y == 'y' || y == 'Y') {
            medicalPrescription.removeLine(pendingRemoval);
        }

        pendingRemoval = null;
        showMedicalPrescription();
    }

    public void setMedicalReport(MedicalReport medicalReport) {
        this.medicalReport = medicalReport;
    }

    public void getLastDiagnTest()
            throws MedicalReportCorruptedException,
            ProceduralException {

        checkState(State.REVISION_STARTED);

        if (medicalReport == null || !cip.equals(medicalReport.getCip()) || !illness.equals(medicalReport.getIllness())) {
            throw new MedicalReportCorruptedException("Medical report is missing or invalid");
        }

        System.out.println(medicalReport.getResultsAssesm());
        System.out.println(medicalReport.getResultsGraphic());
        System.out.println(medicalReport.getOtherObserv());
    }

    public void enterDiagnTestAssess(String assessTest)
            throws ProceduralException {

        checkState(State.REVISION_STARTED);

        addHistoryAnnotation(assessTest);
    }

    public void enterMedicalAssessInHistory(String assess)
            throws ProceduralException {

        checkState(State.PRESCRIPTION_EDITING);

        addHistoryAnnotation(assess);
    }

    private void addHistoryAnnotation(String annotation) {
        try {
            medicalHistory.addMedicalHistoryAnnotations(annotation);
            showMedicalHistory();
        } catch (IncorrectParametersException e) {
            throw new IllegalArgumentException("Invalid medical annotation", e);
        }
    }

    public void setDoctorSignature(DigitalSignature doctorSignature) {
        this.doctorSignature = doctorSignature;
    }

    public void stampeeSignature()
            throws eSignatureException, ProceduralException {

        checkState(State.PRESCRIPTION_EDITED);

        if (!treatmentPeriodEstablished) {
            throw new ProceduralException(
                    "Treatment period has not been established");
        }

        if (doctorSignature == null) {
            throw new eSignatureException(
                    "Doctor signature is not available");
        }

        medicalPrescription.setESign(doctorSignature);

        state = State.PRESCRIPTION_SIGNED;
        showMedicalPrescription();
    }

    public void setMedicalAppointmentsScheduling(MedicalAppointmentsScheduling medicalAppointmentsScheduling) {

        this.medicalAppointmentsScheduling = medicalAppointmentsScheduling;
    }

    public void accessMedicalScheduling()
            throws ConnectException, ProceduralException {

        checkState(State.PRESCRIPTION_VALIDATED);

        if (medicalAppointmentsScheduling == null) {
            throw new ConnectException(
                    "Medical scheduling service is not available");
        }

        medicalAppointmentsScheduling.getCurrentMedicalScheduling();

        state = State.SCHEDULING;
    }

    public void setNextRevision(Date d, LocalTime h, int mSHn, HealthCardID cip, String ill)
            throws ConnectException, BadMedicalAppointmentException, ProceduralException {

        checkState(State.SCHEDULING);

        medicalAppointmentsScheduling.setNextRevision(d, h, mSHn, cip, ill);

        state = State.REVISION_SCHEDULED;
    }
    public void setHealthNationalService(HealthNationalService healthNationalService) {

        this.healthNationalService = healthNationalService;
    }

    public void initRevision(HealthCardID cip, String illness)
            throws ConnectException, HealthCardIDException, AnyCurrentPrescriptionException {

        if (healthNationalService == null) {
            throw new ConnectException("Health national service is not available");
        }

        MedicalHistory history = healthNationalService.getMedicalHistory(cip);

        MedicalPrescription prescription = healthNationalService.getMedicalPrescription(cip, illness);

        this.cip = cip;
        this.illness = illness;
        this.medicalHistory = history;
        this.medicalPrescription = prescription;

        pendingRemoval = null;
        medicalReport = null;
        treatmentPeriodEstablished = false;

        state = State.REVISION_STARTED;
        showMedicalHistory();
        showMedicalPrescription();
    }

    public MedicalPrescription sendHistoryAndPrescription()
            throws ConnectException, HealthCardIDException, AnyCurrentPrescriptionException, IncorrectMedicalPrescriptionException, ProceduralException {

        checkState(State.PRESCRIPTION_SIGNED);

        if (healthNationalService == null) {
            throw new ConnectException("Health national service is not available");
        }

        medicalPrescription = healthNationalService.sendHistoryAndPrescription(cip, medicalHistory, illness, medicalPrescription);

        state = State.PRESCRIPTION_VALIDATED;
        showMedicalPrescription();
        return medicalPrescription;
    }

    private void showMedicalHistory() {
        System.out.println("Medical history");
        System.out.println("Patient: " + medicalHistory.getCip());
        System.out.println("Doctor: " + medicalHistory.getMembShipNumb());

        for (String annotation : medicalHistory.getHistory()) {
            System.out.println(annotation);
        }
    }

    private void showMedicalPrescription() {
        System.out.println(medicalPrescription);
    }

}