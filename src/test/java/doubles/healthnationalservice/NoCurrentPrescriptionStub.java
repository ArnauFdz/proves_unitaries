package doubles.healthnationalservice;

import data.HealthCardID;
import exceptions.AnyCurrentPrescriptionException;
import medicalconsultation.MedicalHistory;
import medicalconsultation.MedicalPrescription;

public class NoCurrentPrescriptionStub extends HealthNationalServiceStub {
    public NoCurrentPrescriptionStub(MedicalHistory history) {
        super(history, null, null);
    }

    @Override
    public MedicalPrescription getMedicalPrescription(HealthCardID cip, String illness)
            throws AnyCurrentPrescriptionException {
        throw new AnyCurrentPrescriptionException("No current prescription");
    }
}
