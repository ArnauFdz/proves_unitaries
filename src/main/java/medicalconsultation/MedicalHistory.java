package medicalconsultation;

import data.HealthCardID;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class MedicalHistory {
    private HealthCardID cip;
    private int membShipNumb;
    private final List<String> history = new ArrayList<>();

    public MedicalHistory(HealthCardID cip, int membShipNumb) throws IncorrectParametersException {
        if (cip == null) {
            throw new IncorrectParametersException("CIP cannot be null");
        }
        if (membShipNumb <= 0) {
            throw new IncorrectParametersException("Membership number must be positive");
        }
        this.cip = cip;
        this.membShipNumb = membShipNumb;
    }

    public HealthCardID getCip() {
        return cip;
    }

    public int getMembShipNumb() {
        return membShipNumb;
    }

    public List<String> getHistory() {
        return Collections.unmodifiableList(history);
    }

    public void addMedicalHistoryAnnotations(String annotation) throws IncorrectParametersException {
        if (annotation == null || annotation.isBlank()) {
            throw new IncorrectParametersException("Annotation cannot be blank");
        }
        history.add(annotation);
    }

    public void setNewDoctor(int newMembShipNumb) throws IncorrectParametersException {
        if (newMembShipNumb <= 0) {
            throw new IncorrectParametersException("Membership number must be positive");
        }
        this.membShipNumb = newMembShipNumb;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MedicalHistory that)) return false;
        return membShipNumb == that.membShipNumb
                && Objects.equals(cip, that.cip)
                && Objects.equals(history, that.history);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cip, membShipNumb, history);
    }
}
