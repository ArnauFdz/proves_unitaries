package doubles.healthnationalservice;

import data.HealthCardID;
import exceptions.HealthCardIDException;
import medicalconsultation.MedicalHistory;

public class UnknownPatientStub extends HealthNationalServiceStub {
    public UnknownPatientStub() {
        super(null, null, null);
    }

    @Override
    public MedicalHistory getMedicalHistory(HealthCardID cip)
            throws HealthCardIDException {
        throw new HealthCardIDException("Patient not found");
    }
}
