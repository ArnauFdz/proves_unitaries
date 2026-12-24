package data;

import exceptions.InvalidDigitalSignatureException;

import java.util.Arrays;

public final class DigitalSignature {
    private final byte[] signature;

    public DigitalSignature(byte[] signature) throws InvalidDigitalSignatureException {
        if (signature == null || signature.length == 0) {
            throw new InvalidDigitalSignatureException("Digital signature cannot be null or empty");
        }
        this.signature = signature.clone();
    }

    public byte[] getSignature() {
        return signature.clone();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;

        DigitalSignature otherSignature = (DigitalSignature) other;
        return Arrays.equals(signature, otherSignature.signature);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(signature);
    }

    @Override
    public String toString() {
        return "DigitalSignature{length=" + signature.length + "}";
    }
}
