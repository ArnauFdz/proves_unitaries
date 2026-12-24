package doubles.medicalappointments;

import java.net.ConnectException;

public class SchedulingUnavailableStub extends SchedulingSpy {
    @Override
    public void getCurrentMedicalScheduling() throws ConnectException {
        throw new ConnectException("Cannot access the medical schedule");
    }
}
