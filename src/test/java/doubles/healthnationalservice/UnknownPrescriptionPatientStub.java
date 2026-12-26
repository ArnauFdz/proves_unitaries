package doubles.healthnationalservice;

import data.HealthCardID;
import exceptions.HealthCardIDException;
import medicalconsultation.MedicalHistory;
import medicalconsultation.MedicalPrescription;

public class UnknownPrescriptionPatientStub extends HealthNationalServiceStub {
    public UnknownPrescriptionPatientStub(MedicalHistory history) {
        super(history, null, null);
    }

    @Override
    public MedicalPrescription getMedicalPrescription(HealthCardID cip, String illness)
            throws HealthCardIDException {
        throw new HealthCardIDException("Patient not found when loading the prescription");
    }
}
