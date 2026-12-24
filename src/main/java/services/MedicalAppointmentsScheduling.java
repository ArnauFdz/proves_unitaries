package services;

import data.HealthCardID;
import exceptions.BadMedicalAppointmentException;

import java.net.ConnectException;
import java.time.LocalTime;
import java.util.Date;

public interface MedicalAppointmentsScheduling {
    void getCurrentMedicalScheduling() throws ConnectException;

    void setNextRevision(Date date, LocalTime time, int doctorNumber, HealthCardID cip, String illness)
            throws ConnectException, BadMedicalAppointmentException;
}
