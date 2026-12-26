package doubles.healthnationalservice;

import data.HealthCardID;
import exceptions.AnyCurrentPrescriptionException;
import exceptions.HealthCardIDException;
import exceptions.IncorrectMedicalPrescriptionException;
import medicalconsultation.MedicalHistory;
import medicalconsultation.MedicalPrescription;
import services.HealthNationalService;

import java.net.ConnectException;

public class HealthNationalServiceStub implements HealthNationalService {
    private final MedicalHistory history;
    private final MedicalPrescription current;
    private final MedicalPrescription registered;
    private HealthCardID sentCip;
    private MedicalHistory sentHistory;
    private String sentIllness;
    private MedicalPrescription sentPrescription;

    public HealthNationalServiceStub(MedicalHistory history, MedicalPrescription current,
                                     MedicalPrescription registered) {
        this.history = history;
        this.current = current;
        this.registered = registered;
    }

    @Override
    public MedicalHistory getMedicalHistory(HealthCardID cip) throws ConnectException, HealthCardIDException {
        return history;
    }

    @Override
    public MedicalPrescription getMedicalPrescription(HealthCardID cip, String illness)
            throws ConnectException, HealthCardIDException, AnyCurrentPrescriptionException {
        return current;
    }

    @Override
    public MedicalPrescription sendHistoryAndPrescription(HealthCardID cip, MedicalHistory history,
                                                          String illness, MedicalPrescription prescription)
            throws ConnectException, HealthCardIDException, AnyCurrentPrescriptionException,
            IncorrectMedicalPrescriptionException {
        sentCip = cip;
        sentHistory = history;
        sentIllness = illness;
        sentPrescription = prescription;
        return generateTreatmCodeAndRegister(prescription);
    }

    @Override
    public MedicalPrescription generateTreatmCodeAndRegister(MedicalPrescription prescription)
            throws ConnectException, HealthCardIDException, AnyCurrentPrescriptionException,
            IncorrectMedicalPrescriptionException {
        return registered;
    }

    public HealthCardID getSentCip() {
        return sentCip;
    }

    public MedicalHistory getSentHistory() {
        return sentHistory;
    }

    public String getSentIllness() {
        return sentIllness;
    }

    public MedicalPrescription getSentPrescription() {
        return sentPrescription;
    }
}
