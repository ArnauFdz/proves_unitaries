package medicalconsultation;

import exceptions.IncorrectParametersException;

import java.util.Objects;

public class Posology {
    private float dose;
    private float freq;
    private FqUnit freqUnit;

    public Posology(float dose, float freq, FqUnit freqUnit) throws IncorrectParametersException {
        validate(dose, freq, freqUnit);
        this.dose = dose;
        this.freq = freq;
        this.freqUnit = freqUnit;
    }

    public float getDose() {
        return dose;
    }

    public void setDose(float dose) throws IncorrectParametersException {
        if (Float.isNaN(dose) || Float.isInfinite(dose) || dose <= 0) {
            throw new IncorrectParametersException("Dose must be positive");
        }
        this.dose = dose;
    }

    public float getFreq() {
        return freq;
    }

    public void setFreq(float freq) throws IncorrectParametersException {
        if (Float.isNaN(freq) || Float.isInfinite(freq) || freq <= 0) {
            throw new IncorrectParametersException("Frequency must be positive");
        }
        this.freq = freq;
    }

    public FqUnit getFreqUnit() {
        return freqUnit;
    }

    public void setFreqUnit(FqUnit freqUnit) throws IncorrectParametersException {
        if (freqUnit == null) {
            throw new IncorrectParametersException("Frequency unit cannot be null");
        }
        this.freqUnit = freqUnit;
    }

    private static void validate(float dose, float freq, FqUnit freqUnit) throws IncorrectParametersException {
        if (Float.isNaN(dose) || Float.isInfinite(dose) || dose <= 0
                || Float.isNaN(freq) || Float.isInfinite(freq) || freq <= 0
                || freqUnit == null) {
            throw new IncorrectParametersException("Invalid posology parameters");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Posology other)) return false;
        return Float.compare(other.dose, dose) == 0
                && Float.compare(other.freq, freq) == 0
                && freqUnit == other.freqUnit;
    }

    @Override
    public int hashCode() {
        return Objects.hash(dose, freq, freqUnit);
    }
}