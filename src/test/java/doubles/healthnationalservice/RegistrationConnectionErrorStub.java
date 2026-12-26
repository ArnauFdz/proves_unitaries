package doubles.healthnationalservice;

import medicalconsultation.MedicalHistory;
import medicalconsultation.MedicalPrescription;

import java.net.ConnectException;

public class RegistrationConnectionErrorStub extends HealthNationalServiceStub {
    public RegistrationConnectionErrorStub(MedicalHistory history, MedicalPrescription current) {
        super(history, current, null);
    }

    @Override
    public MedicalPrescription generateTreatmCodeAndRegister(MedicalPrescription prescription)
            throws ConnectException {
        throw new ConnectException("Cannot register the prescription");
    }
}
