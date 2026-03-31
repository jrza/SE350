package shipping;

import java.util.List;
import java.util.stream.Collectors;

/**
 * A container specialised for {@link USPSPackage} shipments.
 * Adds USPS-specific filtering and summary operations.
 */
public class USPSShipment extends PackageContainer<USPSPackage> {

    private String shipmentId;

    public USPSShipment(String shipmentId) {
        this.shipmentId = shipmentId;
    }

    public String getShipmentId() { return shipmentId; }

    /** Returns all packages matching the given mail class. */
    public List<USPSPackage> getByMailClass(USPSMailClass mailClass) {
        return getAll().stream()
                .filter(p -> p.getMailClass() == mailClass)
                .collect(Collectors.toList());
    }

    /** Returns all flat-rate box packages in this shipment. */
    public List<USPSPackage> getFlatRatePackages() {
        return getAll().stream()
                .filter(USPSPackage::isFlatRateBox)
                .collect(Collectors.toList());
    }

    /** Returns the number of packages with the given mail class. */
    public long countByMailClass(USPSMailClass mailClass) {
        return getAll().stream()
                .filter(p -> p.getMailClass() == mailClass)
                .count();
    }

    @Override
    public String toString() {
        return "=== USPS Shipment [" + shipmentId + "] ===\n" + super.toString();
    }
}
