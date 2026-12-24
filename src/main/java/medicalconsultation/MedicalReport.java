package medicalconsultation;

import data.HealthCardID;
import java.util.Objects;

public class MedicalReport {
    private HealthCardID cip;
    private String nameTech;
    private int membShipNumb;
    private String illness;
    private String resultsAssesm;
    private String resultsGraphic;
    private String otherObserv;

    public MedicalReport(HealthCardID cip, String nameTech, int membShipNumb, String illness)
            throws IncorrectParametersException {
        if (cip == null) {
            throw new IncorrectParametersException("CIP cannot be null");
        }
        if (nameTech == null || nameTech.isBlank()) {
            throw new IncorrectParametersException("Technician name cannot be blank");
        }
        if (membShipNumb <= 0) {
            throw new IncorrectParametersException("Membership number must be positive");
        }
        if (illness == null || illness.isBlank()) {
            throw new IncorrectParametersException("Illness cannot be blank");
        }
        this.cip = cip;
        this.nameTech = nameTech;
        this.membShipNumb = membShipNumb;
        this.illness = illness;
    }

    public HealthCardID getCip() { return cip; }
    public String getNameTech() { return nameTech; }
    public int getMembShipNumb() { return membShipNumb; }
    public String getIllness() { return illness; }
    public String getResultsAssesm() { return resultsAssesm; }
    public String getResultsGraphic() { return resultsGraphic; }
    public String getOtherObserv() { return otherObserv; }

    public void setResultsAssesm(String resultsAssesm) { this.resultsAssesm = resultsAssesm; }
    public void setResultsGraphic(String resultsGraphic) { this.resultsGraphic = resultsGraphic; }
    public void setOtherObserv(String otherObserv) { this.otherObserv = otherObserv; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MedicalReport that)) return false;
        return membShipNumb == that.membShipNumb
                && Objects.equals(cip, that.cip)
                && Objects.equals(nameTech, that.nameTech)
                && Objects.equals(illness, that.illness)
                && Objects.equals(resultsAssesm, that.resultsAssesm)
                && Objects.equals(resultsGraphic, that.resultsGraphic)
                && Objects.equals(otherObserv, that.otherObserv);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cip, nameTech, membShipNumb, illness, resultsAssesm, resultsGraphic, otherObserv);
    }
}