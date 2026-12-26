package doubles.healthnationalservice;

import exceptions.AnyCurrentPrescriptionException;
import medicalconsultation.MedicalHistory;
import medicalconsultation.MedicalPrescription;

public class ExpiredPrescriptionStub extends HealthNationalServiceStub {
    public ExpiredPrescriptionStub(MedicalHistory history, MedicalPrescription current) {
        super(history, current, null);
    }

    @Override
    public MedicalPrescription generateTreatmCodeAndRegister(MedicalPrescription prescription)
            throws AnyCurrentPrescriptionException {
        throw new AnyCurrentPrescriptionException("Prescription is no longer active");
    }
}
