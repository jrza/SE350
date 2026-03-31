package shipping;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Generic container for a collection of shipping packages.
 * Type parameter T must be a subclass of {@link ShippingPackage}.
 *
 * @param <T> the specific package type stored in this container
 */
public class PackageContainer<T extends ShippingPackage> {

    private final List<T> packages = new ArrayList<>();

    /** Adds a package to the container. */
    public void add(T pkg) {
        if (pkg == null) throw new IllegalArgumentException("Package must not be null.");
        packages.add(pkg);
    }

    /** Removes a package by tracking number. Returns true if removed. */
    public boolean removeByTrackingNumber(String trackingNumber) {
        return packages.removeIf(p -> p.getTrackingNumber().equals(trackingNumber));
    }

    /** Returns the package with the given tracking number, or null if not found. */
    public T findByTrackingNumber(String trackingNumber) {
        return packages.stream()
                .filter(p -> p.getTrackingNumber().equals(trackingNumber))
                .findFirst()
                .orElse(null);
    }

    /** Returns an unmodifiable view of all packages in this container. */
    public List<T> getAll() {
        return Collections.unmodifiableList(packages);
    }

    /** Returns the number of packages in this container. */
    public int size() { return packages.size(); }

    /** Returns true if the container has no packages. */
    public boolean isEmpty() { return packages.isEmpty(); }

    /** Removes all packages from the container. */
    public void clear() { packages.clear(); }

    /** Returns the total shipping cost across all packages. */
    public double getTotalCost() {
        return packages.stream()
                .mapToDouble(ShippingPackage::calculateShippingCost)
                .sum();
    }

    /** Returns the total weight across all packages. */
    public double getTotalWeightLbs() {
        return packages.stream()
                .mapToDouble(ShippingPackage::getWeightLbs)
                .sum();
    }

    @Override
    public String toString() {
        if (packages.isEmpty()) return "[Empty container]";
        StringBuilder sb = new StringBuilder();
        for (T pkg : packages) {
            sb.append(pkg).append("\n");
        }
        sb.append(String.format("Total packages: %d | Total cost: $%.2f | Total weight: %.2f lbs",
                size(), getTotalCost(), getTotalWeightLbs()));
        return sb.toString();
    }
}
