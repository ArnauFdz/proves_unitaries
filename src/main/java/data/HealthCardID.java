package data;

import exceptions.InvalidHealthCardIDException;

public final class HealthCardID {
    private final String personalID;

    public HealthCardID(String code) throws InvalidHealthCardIDException {
        if (code == null) {
            throw new InvalidHealthCardIDException("CIP cannot be null");
        }
        if (!code.matches("[A-Za-z0-9]{16}")) {
            throw new InvalidHealthCardIDException("CIP must contain exactly 16 alphanumeric characters");
        }
        this.personalID = code;
    }

    public String getPersonalID() {
        return personalID;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;

        HealthCardID card = (HealthCardID) other;
        return personalID.equals(card.personalID);
    }

    @Override
    public int hashCode() {
        return personalID.hashCode();
    }

    @Override
    public String toString() {
        return "HealthCardID{personal code='" + personalID + "'}";
    }
}
