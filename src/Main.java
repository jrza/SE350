import shipping.*;

public class Main {
    public static void main(String[] args) {

        // ── FedEx shipment ────────────────────────────────────────────────
        FedExShipment fedExShipment = new FedExShipment("FX-2024-001");

        fedExShipment.add(new FedExPackage(
                "794644823798", "123 Sender St, Austin TX",
                "456 Buyer Ave, Dallas TX", 5.0,
                12, 10, 8,
                FedExServiceType.OVERNIGHT, true));

        fedExShipment.add(new FedExPackage(
                "794644823799", "123 Sender St, Austin TX",
                "789 Corp Blvd, Houston TX", 2.5,
                8, 6, 4,
                FedExServiceType.GROUND, false));

        fedExShipment.add(new FedExPackage(
                "794644823800", "123 Sender St, Austin TX",
                "321 Home Ln, San Antonio TX", 10.0,
                18, 14, 12));   // defaults: GROUND, non-residential

        System.out.println(fedExShipment);
        System.out.println();

        // ── USPS shipment ─────────────────────────────────────────────────
        USPSShipment uspsShipment = new USPSShipment("USPS-2024-001");

        uspsShipment.add(new USPSPackage(
                "9400111899223397099857", "100 Shop Rd, Portland OR",
                "200 Home St, Seattle WA", 1.2,
                11, 8, 6,
                USPSMailClass.PRIORITY_MAIL, false));

        uspsShipment.add(new USPSPackage(
                "9400111899223397099858", "100 Shop Rd, Portland OR",
                "300 Office Dr, Tacoma WA", 3.5,
                14, 12, 10,
                USPSMailClass.PRIORITY_MAIL_EXPRESS, true));

        uspsShipment.add(new USPSPackage(
                "9400111899223397099859", "100 Shop Rd, Portland OR",
                "400 Campus Blvd, Eugene OR", 0.8,
                9, 7, 4));      // defaults: PRIORITY_MAIL, non-flat-rate

        System.out.println(uspsShipment);
        System.out.println();

        // ── Mixed generic container ───────────────────────────────────────
        PackageContainer<ShippingPackage> allPackages = new PackageContainer<>();
        fedExShipment.getAll().forEach(allPackages::add);
        uspsShipment.getAll().forEach(allPackages::add);

        System.out.println("=== All Packages (Mixed Container) ===");
        System.out.println(allPackages);
    }
}
