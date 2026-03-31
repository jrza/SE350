package shipping;

/**
 * Abstract base class representing a generic shipping package.
 * All carrier-specific packages extend this class.
 */
public abstract class ShippingPackage {

    private String trackingNumber;
    private String senderAddress;
    private String recipientAddress;
    private double weightLbs;
    private double lengthIn;
    private double widthIn;
    private double heightIn;

    public ShippingPackage(String trackingNumber, String senderAddress,
                           String recipientAddress, double weightLbs,
                           double lengthIn, double widthIn, double heightIn) {
        if (weightLbs <= 0) throw new IllegalArgumentException("Weight must be positive.");
        if (lengthIn <= 0 || widthIn <= 0 || heightIn <= 0)
            throw new IllegalArgumentException("Dimensions must be positive.");

        this.trackingNumber  = trackingNumber;
        this.senderAddress   = senderAddress;
        this.recipientAddress = recipientAddress;
        this.weightLbs       = weightLbs;
        this.lengthIn        = lengthIn;
        this.widthIn         = widthIn;
        this.heightIn        = heightIn;
    }

    // ── Abstract contract ──────────────────────────────────────────────────

    /** Returns the carrier name (e.g. "FedEx", "USPS"). */
    public abstract String getCarrierName();

    /** Calculates and returns the shipping cost in USD. */
    public abstract double calculateShippingCost();

    // ── Derived measurements ───────────────────────────────────────────────

    /** Dimensional weight in lbs using the standard 139 divisor. */
    public double getDimensionalWeightLbs() {
        return (lengthIn * widthIn * heightIn) / 139.0;
    }

    /** Billable weight is the greater of actual weight and dimensional weight. */
    public double getBillableWeightLbs() {
        return Math.max(weightLbs, getDimensionalWeightLbs());
    }

    // ── Getters ────────────────────────────────────────────────────────────

    public String getTrackingNumber()   { return trackingNumber; }
    public String getSenderAddress()    { return senderAddress; }
    public String getRecipientAddress() { return recipientAddress; }
    public double getWeightLbs()        { return weightLbs; }
    public double getLengthIn()         { return lengthIn; }
    public double getWidthIn()          { return widthIn; }
    public double getHeightIn()         { return heightIn; }

    // ── Setters ────────────────────────────────────────────────────────────

    public void setSenderAddress(String senderAddress)       { this.senderAddress = senderAddress; }
    public void setRecipientAddress(String recipientAddress) { this.recipientAddress = recipientAddress; }

    @Override
    public String toString() {
        return String.format("[%s] Tracking: %s | %.2f lbs | %.1f x %.1f x %.1f in | $%.2f",
                getCarrierName(), trackingNumber, weightLbs,
                lengthIn, widthIn, heightIn, calculateShippingCost());
    }
}
