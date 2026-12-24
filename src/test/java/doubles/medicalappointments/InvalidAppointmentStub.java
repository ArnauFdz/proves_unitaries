package doubles.medicalappointments;

import data.HealthCardID;
import exceptions.BadMedicalAppointmentException;

import java.time.LocalTime;
import java.util.Date;

public class InvalidAppointmentStub extends SchedulingSpy {
    @Override
    public void setNextRevision(Date date, LocalTime time, int doctorNumber, HealthCardID cip, String illness)
            throws BadMedicalAppointmentException {
        throw new BadMedicalAppointmentException("Appointment is not available");
    }
}
