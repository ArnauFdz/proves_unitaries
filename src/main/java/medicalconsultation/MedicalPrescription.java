package medicalconsultation;

import data.HealthCardID;
import data.ePrescripCode;
import data.DigitalSignature;
import java.util.Date;
import data.ProductID;
import java.util.Map;
import java.util.HashMap;
import exceptions.ProductAlreadyInPrescriptionException;
import exceptions.IncorrectTakingGuidelinesException;
import exceptions.ProductNotInPrescriptionException;

public class MedicalPrescription {

    private final HealthCardID cip;
    private final int membShipNumb;
    private final String illness;
    private Date prescDate;
    private Date endDate;
    private ePrescripCode prescCode;
    private DigitalSignature eSign;
    private final Map<ProductID, PrescriptionLine> lines = new HashMap<>();

    public MedicalPrescription(HealthCardID cip, int mSHn, String ill)
            throws IncorrectParametersException {

        if (cip == null) {
            throw new IncorrectParametersException("Health card ID cannot be null");
        }

        if (mSHn <= 0) {
            throw new IncorrectParametersException("Membership number must be positive");
        }

        if (ill == null || ill.isBlank()) {
            throw new IncorrectParametersException("Illness cannot be null or blank");
        }

        this.cip = cip;
        this.membShipNumb = mSHn;
        this.illness = ill;
    }

    public HealthCardID getCip() {
        return cip;
    }

    public int getMembShipNumb() {
        return membShipNumb;
    }

    public String getIllness() {
        return illness;
    }
    public Date getPrescDate() {
        return prescDate == null ? null : new Date(prescDate.getTime());
    }

    public void setPrescDate(Date prescDate) {
        this.prescDate = prescDate == null ? null : new Date(prescDate.getTime());
    }

    public Date getEndDate() {
        return endDate == null ? null : new Date(endDate.getTime());
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate == null ? null : new Date(endDate.getTime());
    }

    public ePrescripCode getPrescCode() {
        return prescCode;
    }

    public void setPrescCode(ePrescripCode prescCode) {
        this.prescCode = prescCode;
    }

    public DigitalSignature getESign() {
        return eSign;
    }

    public void setESign(DigitalSignature eSign) {
        this.eSign = eSign;
    }

    public void addLine(ProductID prodID, String[] instruct, int qt)
            throws ProductAlreadyInPrescriptionException,
            IncorrectTakingGuidelinesException {

        if (lines.containsKey(prodID)) {
            throw new ProductAlreadyInPrescriptionException(
                    "Product already in prescription");
        }

        if (prodID == null || instruct == null || instruct.length < 5 || instruct.length > 6 || qt <= 0) {
            throw new IncorrectTakingGuidelinesException(
                    "Invalid or incomplete prescription line");
        }

        try {
            dayMoment moment = dayMoment.valueOf(instruct[0]);
            float duration = Float.parseFloat(instruct[1]);
            float dose = Float.parseFloat(instruct[2]);
            float freq = Float.parseFloat(instruct[3]);
            FqUnit freqUnit = FqUnit.valueOf(instruct[4]);

            String instructions = instruct.length == 6 ? instruct[5] : null;

            TakingGuideline guideline = new TakingGuideline(moment, duration, dose, freq, freqUnit, instructions);

            PrescriptionLine line = new PrescriptionLine(guideline, qt);

            lines.put(prodID, line);

        } catch (IllegalArgumentException | IncorrectParametersException | NullPointerException e) {
            throw new IncorrectTakingGuidelinesException(
                    "Invalid taking guidelines");
        }
    }

    public void modifyDoseInLine(ProductID prodID, float newDose)
            throws ProductNotInPrescriptionException {

        PrescriptionLine line = getLine(prodID);

        try {
            line.getTakingGuideline().getPosology().setDose(newDose);
        } catch (IncorrectParametersException e) {
            throw new IllegalArgumentException("Invalid dose", e);
        }
    }

    public void removeLine(ProductID prodID)
            throws ProductNotInPrescriptionException {

        if (lines.remove(prodID) == null) {
            throw new ProductNotInPrescriptionException("Product not in prescription");
        }
    }

    public int getNumberOfLines() {
        return lines.size();
    }

    public boolean containsProduct(ProductID prodID) {
        return lines.containsKey(prodID);
    }

    public PrescriptionLine getLine(ProductID prodID)
            throws ProductNotInPrescriptionException {

        PrescriptionLine line = lines.get(prodID);

        if (line == null) {
            throw new ProductNotInPrescriptionException(
                    "Product not in prescription");
        }

        return line;
    }

}
