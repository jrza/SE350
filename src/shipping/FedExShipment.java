package shipping;

import java.util.List;
import java.util.stream.Collectors;

/**
 * A container specialised for {@link FedExPackage} shipments.
 * Adds FedEx-specific filtering and summary operations.
 */
public class FedExShipment extends PackageContainer<FedExPackage> {

    private String shipmentId;

    public FedExShipment(String shipmentId) {
        this.shipmentId = shipmentId;
    }

    public String getShipmentId() { return shipmentId; }

    /** Returns all packages matching the given service type. */
    public List<FedExPackage> getByServiceType(FedExServiceType serviceType) {
        return getAll().stream()
                .filter(p -> p.getServiceType() == serviceType)
                .collect(Collectors.toList());
    }

    /** Returns all residential packages in this shipment. */
    public List<FedExPackage> getResidentialPackages() {
        return getAll().stream()
                .filter(FedExPackage::isResidential)
                .collect(Collectors.toList());
    }

    /** Returns the total residential surcharge across all packages in this shipment. */
    public long countByServiceType(FedExServiceType serviceType) {
        return getAll().stream()
                .filter(p -> p.getServiceType() == serviceType)
                .count();
    }

    @Override
    public String toString() {
        return "=== FedEx Shipment [" + shipmentId + "] ===\n" + super.toString();
    }
}
