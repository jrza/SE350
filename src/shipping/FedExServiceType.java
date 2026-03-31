package shipping;

/** Available FedEx service levels. */
public enum FedExServiceType {
    GROUND               ("FedEx Ground",                0.50),
    EXPRESS_SAVER        ("FedEx Express Saver (3-day)", 1.10),
    TWO_DAY              ("FedEx 2Day",                  1.50),
    OVERNIGHT            ("FedEx Standard Overnight",    2.25),
    PRIORITY_OVERNIGHT   ("FedEx Priority Overnight",    2.75),
    INTERNATIONAL_PRIORITY("FedEx International Priority", 4.00);

    private final String displayName;
    /** Rate multiplier applied per billable pound on top of the base rate. */
    private final double rateMultiplier;

    FedExServiceType(String displayName, double rateMultiplier) {
        this.displayName    = displayName;
        this.rateMultiplier = rateMultiplier;
    }

    public String getDisplayName()   { return displayName; }
    public double getRateMultiplier() { return rateMultiplier; }
}
