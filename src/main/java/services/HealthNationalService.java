package services;

import data.HealthCardID;
import exceptions.AnyCurrentPrescriptionException;
import exceptions.HealthCardIDException;
import exceptions.IncorrectMedicalPrescriptionException;
import medicalconsultation.MedicalHistory;
import medicalconsultation.MedicalPrescription;

import java.net.ConnectException;

public interface HealthNationalService {
    MedicalHistory getMedicalHistory(HealthCardID cip) throws ConnectException, HealthCardIDException;

    MedicalPrescription getMedicalPrescription(HealthCardID cip, String illness)
            throws ConnectException, HealthCardIDException, AnyCurrentPrescriptionException;

    MedicalPrescription sendHistoryAndPrescription(HealthCardID cip, MedicalHistory history, String illness,
                                                   MedicalPrescription prescription)
            throws ConnectException, HealthCardIDException, AnyCurrentPrescriptionException,
            IncorrectMedicalPrescriptionException;

    MedicalPrescription generateTreatmCodeAndRegister(MedicalPrescription prescription)
            throws ConnectException, HealthCardIDException, AnyCurrentPrescriptionException,
            IncorrectMedicalPrescriptionException;
}
