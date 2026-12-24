package medicalconsultation;

import data.HealthCardID;
import exceptions.ProceduralException;
import exceptions.IncorrectEndingDateException;
import java.util.Date;
import java.time.LocalDate;
import java.time.ZoneId;

public class ConsultationTerminal {

    private HealthCardID cip;
    private String illness;
    private MedicalPrescription medicalPrescription;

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

        if (!endingDate.isAfter(today)) {
            throw new IncorrectEndingDateException(
                    "Invalid treatment ending date");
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
    }



}
