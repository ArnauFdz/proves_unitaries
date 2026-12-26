package doubles.healthnationalservice;

import exceptions.HealthCardIDException;
import medicalconsultation.MedicalHistory;
import medicalconsultation.MedicalPrescription;

public class UnknownPatientAtRegistrationStub extends HealthNationalServiceStub {
    public UnknownPatientAtRegistrationStub(MedicalHistory history, MedicalPrescription current) {
        super(history, current, null);
    }

    @Override
    public MedicalPrescription generateTreatmCodeAndRegister(MedicalPrescription prescription)
            throws HealthCardIDException {
        throw new HealthCardIDException("Patient not found at registration");
    }
}
