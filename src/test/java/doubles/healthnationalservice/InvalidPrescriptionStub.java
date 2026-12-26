package doubles.healthnationalservice;

import exceptions.IncorrectMedicalPrescriptionException;
import medicalconsultation.MedicalHistory;
import medicalconsultation.MedicalPrescription;

public class InvalidPrescriptionStub extends HealthNationalServiceStub {
    public InvalidPrescriptionStub(MedicalHistory history, MedicalPrescription current) {
        super(history, current, null);
    }

    @Override
    public MedicalPrescription generateTreatmCodeAndRegister(MedicalPrescription prescription)
            throws IncorrectMedicalPrescriptionException {
        throw new IncorrectMedicalPrescriptionException("Prescription rejected");
    }
}
