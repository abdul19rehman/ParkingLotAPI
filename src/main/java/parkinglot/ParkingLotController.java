package parkinglot;

import org.springframework.web.bind.annotation.*;
import parkinglot.entities.ParkingFloor;
import parkinglot.entities.ParkingSpot;
import parkinglot.entities.ParkingTicket;
import parkinglot.strategy.fee.VehicleBasedFeeStrategy;
import parkinglot.vehicle.*;

import java.util.*;

@RestController
@RequestMapping("/parkinglot")
public class ParkingLotController {

    private final ParkingLot parkingLot = ParkingLot.getInstance();

    // Constructor to initialize the parking lot (instead of main())
    public ParkingLotController() {
        // Add floors and spots
        ParkingFloor floor1 = new ParkingFloor(1);
        floor1.addSpot(new ParkingSpot("F1-S1", VehicleSize.SMALL));
        floor1.addSpot(new ParkingSpot("F1-M1", VehicleSize.MEDIUM));
        floor1.addSpot(new ParkingSpot("F1-L1", VehicleSize.LARGE));

        ParkingFloor floor2 = new ParkingFloor(2);
        floor2.addSpot(new ParkingSpot("F2-M1", VehicleSize.MEDIUM));
        floor2.addSpot(new ParkingSpot("F2-M2", VehicleSize.MEDIUM));

        parkingLot.addFloor(floor1);
        parkingLot.addFloor(floor2);

        parkingLot.setFeeStrategy(new VehicleBasedFeeStrategy());
    }

    // 1. Park a vehicle
    @PostMapping("/park")
    public String parkVehicle(@RequestParam String license,
                              @RequestParam String type) {
        Vehicle vehicle;
        switch (type.toUpperCase()) {
            case "BIKE" -> vehicle = new Bike(license);
            case "CAR" -> vehicle = new Car(license);
            case "TRUCK" -> vehicle = new Truck(license);
            default -> throw new IllegalArgumentException("Invalid vehicle type: " + type);
        }

        Optional<ParkingTicket> ticketOpt = parkingLot.parkVehicle(vehicle);
        return ticketOpt.map(ticket -> "Vehicle parked. Ticket ID: " + ticket.getTicketId())
                .orElse("No available spot for vehicle: " + license);
    }

    // 2. Unpark a vehicle
    @PostMapping("/unpark")
    public String unparkVehicle(@RequestParam String license) {
        Optional<Double> feeOpt = parkingLot.unparkVehicle(license);
        return feeOpt.map(fee -> "Vehicle " + license + " unparked. Fee: $" + fee)
                .orElse("No active ticket found for vehicle: " + license);
    }

    // 3. Check availability (all floors + spots)
    @GetMapping("/availability")
    public Map<String, Object> checkAvailability() {
        Map<String, Object> status = new LinkedHashMap<>();
        for (ParkingFloor floor : parkingLot.getInstance().floors) {
            Map<String, String> floorStatus = new LinkedHashMap<>();
            for (ParkingSpot spot : floor.getSpots()) {
                floorStatus.put(spot.getSpotId(),
                        spot.isAvailable() ? "AVAILABLE" : "OCCUPIED by " + spot.getParkedVehicle().getLicenseNumber());
            }
            status.put("Floor " + floor.getFloorNumber(), floorStatus);
        }
        return status;
    }
}
