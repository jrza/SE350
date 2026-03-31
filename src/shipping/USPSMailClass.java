package shipping;

/** Available USPS mail / service classes. */
public enum USPSMailClass {
    FIRST_CLASS          ("First-Class Mail",            0.40),
    PRIORITY_MAIL        ("Priority Mail",               0.85),
    PRIORITY_MAIL_EXPRESS("Priority Mail Express",       1.60),
    PARCEL_SELECT        ("Parcel Select Ground",        0.35),
    MEDIA_MAIL           ("Media Mail",                  0.20),
    RETAIL_GROUND        ("USPS Retail Ground",          0.45);

    private final String displayName;
    /** Rate multiplier applied per billable pound on top of the base rate. */
    private final double rateMultiplier;

    USPSMailClass(String displayName, double rateMultiplier) {
        this.displayName    = displayName;
        this.rateMultiplier = rateMultiplier;
    }

    public String getDisplayName()    { return displayName; }
    public double getRateMultiplier() { return rateMultiplier; }
}
