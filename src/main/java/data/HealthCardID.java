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
}
