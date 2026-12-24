package doubles.medicalappointments;

import data.HealthCardID;

import java.net.ConnectException;
import java.time.LocalTime;
import java.util.Date;

public class RevisionConnectionErrorStub extends SchedulingSpy {
    @Override
    public void setNextRevision(Date date, LocalTime time, int doctorNumber, HealthCardID cip, String illness)
            throws ConnectException {
        throw new ConnectException("Connection lost while booking the revision");
    }
}
