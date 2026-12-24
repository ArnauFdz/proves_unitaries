package exceptions;

public class InvalidDigitalSignatureException extends Exception {
    public InvalidDigitalSignatureException(String message) {
        super(message);
    }
}
