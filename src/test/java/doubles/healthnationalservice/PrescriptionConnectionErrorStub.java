package doubles.healthnationalservice;

import data.HealthCardID;
import medicalconsultation.MedicalHistory;
import medicalconsultation.MedicalPrescription;

import java.net.ConnectException;

public class PrescriptionConnectionErrorStub extends HealthNationalServiceStub {
    public PrescriptionConnectionErrorStub(MedicalHistory history) {
        super(history, null, null);
    }

    @Override
    public MedicalPrescription getMedicalPrescription(HealthCardID cip, String illness)
            throws ConnectException {
        throw new ConnectException("Cannot load the prescription");
    }
}
