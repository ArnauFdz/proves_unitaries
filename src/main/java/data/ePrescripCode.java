package data;

import exceptions.InvalidEPrescripCodeException;

public final class ePrescripCode {
    private final String prescripCode;

    public ePrescripCode(String code) throws InvalidEPrescripCodeException {
        if (code == null) {
            throw new InvalidEPrescripCodeException("Prescription code cannot be null");
        }
        if (!code.matches("RX[0-9]{8}")) {
            throw new InvalidEPrescripCodeException("Prescription code must start with RX followed by 8 digits");
        }
        this.prescripCode = code;
    }

    public String getPrescripCode() {
        return prescripCode;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;

        ePrescripCode code = (ePrescripCode) other;
        return prescripCode.equals(code.prescripCode);
    }

    @Override
    public int hashCode() {
        return prescripCode.hashCode();
    }

    @Override
    public String toString() {
        return "ePrescripCode{prescripCode='" + prescripCode + "'}";
    }
}
