package medicalconsultation;

import exceptions.IncorrectParametersException;

import java.util.Objects;

public class TakingGuideline {
    private dayMoment dMoment;
    private float duration;
    private Posology posology;
    private String instructions;

    public TakingGuideline(dayMoment dMoment, float duration, float dose, float freq,
                           FqUnit freqUnit, String instructions) throws IncorrectParametersException {
        if (dMoment == null) {
            throw new IncorrectParametersException("Day moment cannot be null");
        }
        if (Float.isNaN(duration) || Float.isInfinite(duration) || duration <= 0) {
            throw new IncorrectParametersException("Duration must be positive");
        }
        this.dMoment = dMoment;
        this.duration = duration;
        this.posology = new Posology(dose, freq, freqUnit);
        this.instructions = instructions;
    }

    public dayMoment getdMoment() {
        return dMoment;
    }

    public float getDuration() {
        return duration;
    }

    public Posology getPosology() {
        return posology;
    }

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TakingGuideline other)) return false;
        return Float.compare(other.duration, duration) == 0
                && dMoment == other.dMoment
                && Objects.equals(posology, other.posology)
                && Objects.equals(instructions, other.instructions);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dMoment, duration, posology, instructions);
    }
}