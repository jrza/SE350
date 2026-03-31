package shipping;

/**
 * Represents a USPS shipping package.
 *
 * Cost formula:
 *   base rate ($3.50) + (billable weight * $2.50 * mail-class multiplier)
 *   + flat rate box discount if applicable (-$1.00)
 */
public class USPSPackage extends ShippingPackage {

    private static final double BASE_RATE             = 3.50;
    private static final double RATE_PER_LB           = 2.50;
    private static final double FLAT_RATE_DISCOUNT     = 1.00;

    private USPSMailClass mailClass;
    private boolean isFlatRateBox;

    public USPSPackage(String trackingNumber, String senderAddress,
                       String recipientAddress, double weightLbs,
                       double lengthIn, double widthIn, double heightIn,
                       USPSMailClass mailClass, boolean isFlatRateBox) {
        super(trackingNumber, senderAddress, recipientAddress,
              weightLbs, lengthIn, widthIn, heightIn);
        this.mailClass     = mailClass;
        this.isFlatRateBox = isFlatRateBox;
    }

    /** Convenience constructor — defaults to PRIORITY_MAIL, non-flat-rate. */
    public USPSPackage(String trackingNumber, String senderAddress,
                       String recipientAddress, double weightLbs,
                       double lengthIn, double widthIn, double heightIn) {
        this(trackingNumber, senderAddress, recipientAddress,
             weightLbs, lengthIn, widthIn, heightIn,
             USPSMailClass.PRIORITY_MAIL, false);
    }

    // ── ShippingPackage implementation ─────────────────────────────────────

    @Override
    public String getCarrierName() { return "USPS"; }

    @Override
    public double calculateShippingCost() {
        double cost = BASE_RATE
                + (getBillableWeightLbs() * RATE_PER_LB * mailClass.getRateMultiplier());
        if (isFlatRateBox) cost -= FLAT_RATE_DISCOUNT;
        return Math.max(cost, 0);
    }

    // ── Getters / setters ──────────────────────────────────────────────────

    public USPSMailClass getMailClass()               { return mailClass; }
    public boolean isFlatRateBox()                    { return isFlatRateBox; }
    public void setMailClass(USPSMailClass mailClass) { this.mailClass = mailClass; }
    public void setFlatRateBox(boolean flatRateBox)   { this.isFlatRateBox = flatRateBox; }

    @Override
    public String toString() {
        return super.toString()
                + String.format(" | %s%s",
                        mailClass.getDisplayName(),
                        isFlatRateBox ? " [Flat Rate]" : "");
    }
}
