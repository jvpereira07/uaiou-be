package com.uaiou.backend.domain.entities.business.address;
import com.uaiou.backend.domain.exceptions.ValidationException;

import java.util.Objects;

public final class Coordinates {

    private static final double EARTH_RADIUS_KM = 6371.0;

    private final double latitude;
    private final double longitude;

    public Coordinates(
            double latitude,
            double longitude
    ) {

        validateLatitude(latitude);
        validateLongitude(longitude);

        this.latitude = latitude;
        this.longitude = longitude;
    }

    private void validateLatitude(double latitude) {
        if (latitude < -90 || latitude > 90) {
            throw new ValidationException(
                    "Invalid Latitude."
            );
        }
    }

    private void validateLongitude(double longitude) {
        if (longitude < -180 || longitude > 180) {
            throw new IllegalArgumentException(
                    "Invalid Longitude."
            );
        }
    }

    public double distanceTo(Coordinates other) {

        Objects.requireNonNull(other);

        double lat1 = Math.toRadians(this.latitude);
        double lon1 = Math.toRadians(this.longitude);

        double lat2 = Math.toRadians(other.latitude);
        double lon2 = Math.toRadians(other.longitude);

        double deltaLat = lat2 - lat1;
        double deltaLon = lon2 - lon1;

        double a =
                Math.sin(deltaLat / 2)
                        * Math.sin(deltaLat / 2)
                        +
                        Math.cos(lat1)
                                * Math.cos(lat2)
                                *
                                Math.sin(deltaLon / 2)
                                * Math.sin(deltaLon / 2);

        double c =
                2
                        * Math.atan2(
                        Math.sqrt(a),
                        Math.sqrt(1 - a)
                );

        return EARTH_RADIUS_KM * c;
    }

    public boolean isNear(
            Coordinates other,
            double radiusKm
    ) {
        return distanceTo(other) <= radiusKm;
    }

    public double latitude() {
        return latitude;
    }

    public double longitude() {
        return longitude;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;

        if (!(o instanceof Coordinates other))
            return false;

        return Double.compare(
                latitude,
                other.latitude
        ) == 0
                &&
                Double.compare(
                        longitude,
                        other.longitude
                ) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                latitude,
                longitude
        );
    }
}
