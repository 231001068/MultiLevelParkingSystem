package util;

import enums.VehicleType;

import java.time.Duration;
import java.time.LocalDateTime;

public class BillCalculator {

    public static double calculateBill(VehicleType vehicleType,
                                       LocalDateTime entryTime,
                                       LocalDateTime exitTime) {

        long minutes = Duration.between(entryTime, exitTime).toMinutes();

        // Round up to the next hour
        long hours = (long) Math.ceil(minutes / 60.0);

        // Minimum 1 hour charge
        if (hours == 0) {
            hours = 1;
        }

        double ratePerHour = getRate(vehicleType);

        return hours * ratePerHour;
    }

    private static double getRate(VehicleType vehicleType) {

        switch (vehicleType) {

            case BIKE:
                return 20;

            case CAR:
                return 50;

            case EV:
                return 60;

            case TRUCK:
                return 100;

            default:
                throw new IllegalArgumentException("Invalid Vehicle Type");
        }
    }
}
