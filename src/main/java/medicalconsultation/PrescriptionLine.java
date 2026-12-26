package medicalconsultation;

public class PrescriptionLine {

    private final TakingGuideline takingGuideline;
    private final int quantity;

    public PrescriptionLine(TakingGuideline takingGuideline, int quantity)
            throws IncorrectParametersException {

        if (takingGuideline == null) {
            throw new IncorrectParametersException(
                    "Taking guideline cannot be null");
        }

        if (quantity <= 0) {
            throw new IncorrectParametersException(
                    "Quantity must be positive");
        }

        this.takingGuideline = takingGuideline;
        this.quantity = quantity;
    }

    public TakingGuideline getTakingGuideline() {
        return takingGuideline;
    }

    public int getQuantity() {
        return quantity;
    }
}