package doubles.medicalappointments;

import data.HealthCardID;
import exceptions.BadMedicalAppointmentException;
import services.MedicalAppointmentsScheduling;

import java.net.ConnectException;
import java.time.LocalTime;
import java.util.Date;

public class SchedulingSpy implements MedicalAppointmentsScheduling {
    private boolean accessed;
    private Date date;
    private LocalTime time;
    private int doctorNumber;
    private HealthCardID cip;
    private String illness;

    @Override
    public void getCurrentMedicalScheduling() throws ConnectException {
        accessed = true;
    }

    @Override
    public void setNextRevision(Date date, LocalTime time, int doctorNumber, HealthCardID cip, String illness)
            throws ConnectException, BadMedicalAppointmentException {
        this.date = new Date(date.getTime());
        this.time = time;
        this.doctorNumber = doctorNumber;
        this.cip = cip;
        this.illness = illness;
    }

    public boolean wasAccessed() {
        return accessed;
    }

    public Date getDate() {
        return date == null ? null : new Date(date.getTime());
    }

    public LocalTime getTime() {
        return time;
    }

    public int getDoctorNumber() {
        return doctorNumber;
    }

    public HealthCardID getCip() {
        return cip;
    }

    public String getIllness() {
        return illness;
    }
}
