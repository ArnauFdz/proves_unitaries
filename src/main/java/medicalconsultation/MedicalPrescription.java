package medicalconsultation;

import data.HealthCardID;
import data.ePrescripCode;
import data.DigitalSignature;
import java.util.Date;

public class MedicalPrescription {

    private final HealthCardID cip;
    private final int membShipNumb;
    private final String illness;
    private Date prescDate;
    private Date endDate;
    private ePrescripCode prescCode;
    private DigitalSignature eSign;

    public MedicalPrescription(HealthCardID cip,
                               int mSHn, String ill) {
        this.cip = cip;
        this.membShipNumb = mSHn;
        this.illness = ill;
    }

    public HealthCardID getCip() {
        return cip;
    }

    public int getMembShipNumb() {
        return membShipNumb;
    }

    public String getIllness() {
        return illness;
    }
    public Date getPrescDate() {
        return prescDate == null ? null : new Date(prescDate.getTime());
    }

    public void setPrescDate(Date prescDate) {
        this.prescDate = prescDate == null ? null : new Date(prescDate.getTime());
    }

    public Date getEndDate() {
        return endDate == null ? null : new Date(endDate.getTime());
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate == null ? null : new Date(endDate.getTime());
    }

    public ePrescripCode getPrescCode() {
        return prescCode;
    }

    public void setPrescCode(ePrescripCode prescCode) {
        this.prescCode = prescCode;
    }

    public DigitalSignature getESign() {
        return eSign;
    }

    public void setESign(DigitalSignature eSign) {
        this.eSign = eSign;
    }

}
