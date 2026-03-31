package shipping;

/**
 * Represents a FedEx shipping package.
 *
 * Cost formula:
 *   base rate ($7.50) + (billable weight * $4.00 * service multiplier)
 *   + residential surcharge if applicable ($3.50)
 */
public class FedExPackage extends ShippingPackage {

    private static final double BASE_RATE            = 7.50;
    private static final double RATE_PER_LB          = 4.00;
    private static final double RESIDENTIAL_SURCHARGE = 3.50;

    private FedExServiceType serviceType;
    private boolean isResidential;

    public FedExPackage(String trackingNumber, String senderAddress,
                        String recipientAddress, double weightLbs,
                        double lengthIn, double widthIn, double heightIn,
                        FedExServiceType serviceType, boolean isResidential) {
        super(trackingNumber, senderAddress, recipientAddress,
              weightLbs, lengthIn, widthIn, heightIn);
        this.serviceType   = serviceType;
        this.isResidential = isResidential;
    }

    /** Convenience constructor — defaults to GROUND, non-residential. */
    public FedExPackage(String trackingNumber, String senderAddress,
                        String recipientAddress, double weightLbs,
                        double lengthIn, double widthIn, double heightIn) {
        this(trackingNumber, senderAddress, recipientAddress,
             weightLbs, lengthIn, widthIn, heightIn,
             FedExServiceType.GROUND, false);
    }

    // ── ShippingPackage implementation ─────────────────────────────────────

    @Override
    public String getCarrierName() { return "FedEx"; }

    @Override
    public double calculateShippingCost() {
        double cost = BASE_RATE
                + (getBillableWeightLbs() * RATE_PER_LB * serviceType.getRateMultiplier());
        if (isResidential) cost += RESIDENTIAL_SURCHARGE;
        return cost;
    }

    // ── Getters / setters ──────────────────────────────────────────────────

    public FedExServiceType getServiceType()          { return serviceType; }
    public boolean isResidential()                    { return isResidential; }
    public void setServiceType(FedExServiceType type) { this.serviceType = type; }
    public void setResidential(boolean residential)   { this.isResidential = residential; }

    @Override
    public String toString() {
        return super.toString()
                + String.format(" | %s%s",
                        serviceType.getDisplayName(),
                        isResidential ? " [Residential]" : "");
    }
}
