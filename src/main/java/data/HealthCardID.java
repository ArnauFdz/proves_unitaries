package data;

import exceptions.InvalidHealthCardIDException;

public final class HealthCardID {
    private final String personalID;

    public HealthCardID(String code) throws InvalidHealthCardIDException {
        if (code == null) {
            throw new InvalidHealthCardIDException("CIP cannot be null");
        }
        this.personalID = code;
    }

    public String getPersonalID() {
        return personalID;
    }
}
