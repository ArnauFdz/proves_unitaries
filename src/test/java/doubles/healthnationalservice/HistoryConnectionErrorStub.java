package doubles.healthnationalservice;

import data.HealthCardID;
import medicalconsultation.MedicalHistory;

import java.net.ConnectException;

public class HistoryConnectionErrorStub extends HealthNationalServiceStub {
    public HistoryConnectionErrorStub() {
        super(null, null, null);
    }

    @Override
    public MedicalHistory getMedicalHistory(HealthCardID cip)
            throws ConnectException {
        throw new ConnectException("Cannot load the medical history");
    }
}
