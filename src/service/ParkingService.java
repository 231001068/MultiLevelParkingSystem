package service;

import enitities.ParkingFloor;
import enitities.ParkingSlot;
import enitities.Ticket;
import enitities.Vehicle;
import enums.SlotStatus;
import enums.SlotType;
import enums.TicketStatus;
import enums.VehicleType;
import exception.DuplicateVehicleException;
import util.BillCalculator;
import util.IdGenerator;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;

public class ParkingService {

    private final List<ParkingFloor> floors = new ArrayList<>();

    private final Map<Integer, Ticket> activeTickets = new HashMap<>();

    private final Map<Integer, Ticket> reservedTickets = new HashMap<>();

    private final Map<String, Vehicle> vehicleMap = new HashMap<>();

    private final ArrayDeque<Ticket> waitingQueue = new ArrayDeque<>();

    private double totalRevenue = 0;

    public void initializeParking(int totalFloors,
                                  int bikeSlots,
                                  int carSlots,
                                  int evSlots,
                                  int truckSlots) {

        for (int i = 1; i <= totalFloors; i++) {

            ParkingFloor floor =
                    new ParkingFloor(IdGenerator.floorNoGenerator());

            createSlots(floor, SlotType.BIKE, bikeSlots);
            createSlots(floor, SlotType.CAR, carSlots);
            createSlots(floor, SlotType.EV, evSlots);
            createSlots(floor, SlotType.TRUCK, truckSlots);

            floors.add(floor);
        }

        System.out.println("Parking Initialized Successfully.");
    }

    private void createSlots(ParkingFloor floor,
                             SlotType slotType,
                             int count) {

        for (int i = 1; i <= count; i++) {

            ParkingSlot slot =
                    new ParkingSlot(
                            IdGenerator.slotIdGenerator(),
                            slotType
                    );

            slot.setParkingFloor(floor);

            floor.getFloorMap()
                    .get(slotType)
                    .add(slot);
        }
    }

    public void displayParkingStructure() {

        System.out.println("\n<<<<<PARKING STRUCTURE>>>>>");

        for (ParkingFloor floor : floors) {

            System.out.println("\nFloor : " + floor.getFloorNumber());

            for (SlotType slotType : SlotType.values()) {

                List<ParkingSlot> slots = floor.getFloorMap().get(slotType);

                System.out.println("\n" + slotType + " Slots (" + slots.size() + ")");

                for (ParkingSlot slot : slots) {

                    System.out.println(
                            "Slot ID : " + slot.getSlotId() +
                                    " | Status : " + slot.getSlotStatus()
                    );
                }
            }

            System.out.println("----------------------------------------");
        }
    }

    private ParkingSlot findNearestSlot(VehicleType vehicleType) {

        SlotType slotType = SlotType.valueOf(vehicleType.name());

        for (ParkingFloor floor : floors) {

            List<ParkingSlot> slots =
                    floor.getFloorMap().get(slotType);

            for (ParkingSlot slot : slots) {

                if (slot.getSlotStatus() == SlotStatus.AVAILABLE) {
                    return slot;
                }
            }
        }

        return null;
    }

    private void validateVehicle(String vehicleNumber,
                                 VehicleType vehicleType) {

        if (vehicleNumber == null ||
                vehicleNumber.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Invalid Vehicle Number"
            );
        }

        if (vehicleType == null) {

            throw new IllegalArgumentException(
                    "Invalid Vehicle Type"
            );
        }
    }

    private void checkDuplicateVehicle(String vehicleNumber) {

        if (vehicleMap.containsKey(vehicleNumber)) {

            throw new DuplicateVehicleException(
                    "Vehicle already exists."
            );
        }
    }

    private int countSlots(SlotStatus status) {

        int count = 0;

        for (ParkingFloor floor : floors) {

            for (SlotType slotType : SlotType.values()) {

                for (ParkingSlot slot :
                        floor.getFloorMap().get(slotType)) {

                    if (slot.getSlotStatus() == status) {
                        count++;
                    }
                }
            }
        }

        return count;
    }

    private void expireReservations() {

        Iterator<Map.Entry<Integer, Ticket>> iterator =
                reservedTickets.entrySet().iterator();

        while (iterator.hasNext()) {

            Map.Entry<Integer, Ticket> entry =
                    iterator.next();

            Ticket ticket = entry.getValue();

            long minutes =
                    Duration.between(
                                    ticket.getReservationTime(),
                                    LocalDateTime.now())
                            .toMinutes();

            if (minutes >= 30) {

                ParkingSlot slot = ticket.getParkingSlot();

                slot.setSlotStatus(SlotStatus.AVAILABLE);
                slot.setActiveTicket(null);

                vehicleMap.remove(
                        ticket.getVehicle()
                                .getVehicleNumber());

                iterator.remove();

                System.out.println(
                        "Reservation Expired : "
                                + ticket.getTicketId());
            }
        }
    }

    public void parkVehicle(String vehicleNumber,
                            VehicleType vehicleType) {

        expireReservations();

        validateVehicle(vehicleNumber, vehicleType);

        checkDuplicateVehicle(vehicleNumber);

        Vehicle vehicle = new Vehicle(
                IdGenerator.vehicleIdGenerator(),
                vehicleNumber,
                vehicleType
        );

        vehicleMap.put(vehicleNumber, vehicle);

        ParkingSlot slot = findNearestSlot(vehicleType);

        Ticket ticket = new Ticket(
                IdGenerator.ticketIdGenerator(),
                vehicle,
                slot
        );

        if (slot == null) {

            ticket.setTicketStatus(TicketStatus.WAITING);

            waitingQueue.offerLast(ticket);

            System.out.println("\nParking Full.");
            System.out.println("Vehicle Added To Waiting Queue.");

            return;
        }

        ticket.setEntryDateTime(LocalDateTime.now());

        ticket.setTicketStatus(TicketStatus.PARKED);

        slot.setSlotStatus(SlotStatus.OCCUPIED);

        slot.setActiveTicket(ticket);

        activeTickets.put(ticket.getTicketId(), ticket);

        System.out.println("\nVehicle Parked Successfully");

        ticket.displayDetails();
    }

    public void reserveSlot(String vehicleNumber,
                            VehicleType vehicleType) {

        expireReservations();

        validateVehicle(vehicleNumber, vehicleType);

        checkDuplicateVehicle(vehicleNumber);

        ParkingSlot slot = findNearestSlot(vehicleType);

        if (slot == null) {

            System.out.println("\nReservation Failed.");
            System.out.println("No Slot Available.");

            return;
        }

        Vehicle vehicle = new Vehicle(
                IdGenerator.vehicleIdGenerator(),
                vehicleNumber,
                vehicleType
        );

        vehicleMap.put(vehicleNumber, vehicle);

        Ticket ticket = new Ticket(
                IdGenerator.ticketIdGenerator(),
                vehicle,
                slot
        );

        ticket.setReservationTime(LocalDateTime.now());

        ticket.setTicketStatus(TicketStatus.RESERVED);

        slot.setSlotStatus(SlotStatus.RESERVED);

        slot.setActiveTicket(ticket);

        reservedTickets.put(ticket.getTicketId(), ticket);

        System.out.println("\nReservation Successful");

        ticket.displayDetails();
    }

    public void confirmReservation(int ticketId) {

        expireReservations();

        Ticket ticket = reservedTickets.get(ticketId);

        if (ticket == null) {

            System.out.println("Reservation Not Found.");

            return;
        }
        ParkingSlot slot = ticket.getParkingSlot();

        ticket.setEntryDateTime(LocalDateTime.now());

        ticket.setReservationTime(null);

        ticket.setTicketStatus(TicketStatus.PARKED);

        slot.setSlotStatus(SlotStatus.OCCUPIED);

        slot.setActiveTicket(ticket);

        activeTickets.put(ticketId, ticket);

        reservedTickets.remove(ticketId);

        System.out.println("\nReservation Confirmed.");

        ticket.displayDetails();
    }

    public void exitVehicle(int ticketId) {

        expireReservations();

        Ticket ticket = activeTickets.get(ticketId);

        if (ticket == null) {

            System.out.println("Invalid Ticket.");

            return;
        }

        ParkingSlot slot = ticket.getParkingSlot();

        ticket.setExitDateTime(LocalDateTime.now());

        double amount = BillCalculator.calculateBill(
                ticket.getVehicle().getVehicleType(),
                ticket.getEntryDateTime(),
                ticket.getExitDateTime());

        ticket.setAmount(amount);

        totalRevenue += amount;

        ticket.setTicketStatus(TicketStatus.EXITED);

        slot.setSlotStatus(SlotStatus.AVAILABLE);

        slot.setActiveTicket(null);

        activeTickets.remove(ticketId);

        vehicleMap.remove(ticket.getVehicle().getVehicleNumber());

        System.out.println("\nVehicle Exited Successfully");

        ticket.displayDetails();

        assignWaitingTickets(slot);
    }

    private void assignWaitingTickets(ParkingSlot freeSlot) {

        if (waitingQueue.isEmpty()) {
            return;
        }

        Iterator<Ticket> iterator = waitingQueue.iterator();

        while (iterator.hasNext()) {

            Ticket ticket = iterator.next();

            SlotType requiredSlot =
                    SlotType.valueOf(
                            ticket.getVehicle()
                                    .getVehicleType()
                                    .name());

            if (requiredSlot == freeSlot.getSlotType()) {

                iterator.remove();

                ticket.setParkingSlot(freeSlot);

                ticket.setEntryDateTime(LocalDateTime.now());

                ticket.setTicketStatus(TicketStatus.PARKED);

                freeSlot.setSlotStatus(SlotStatus.OCCUPIED);

                freeSlot.setActiveTicket(ticket);

                activeTickets.put(ticket.getTicketId(), ticket);

                System.out.println("\nWaiting Vehicle Allocated");

                ticket.displayDetails();

                return;
            }
        }
    }

    public void searchVehicle(String vehicleNumber) {

        expireReservations();

        Vehicle vehicle = vehicleMap.get(vehicleNumber);

        if (vehicle == null) {

            System.out.println("Vehicle Not Found.");

            return;
        }

        for (Ticket ticket : activeTickets.values()) {

            if (ticket.getVehicle()
                    .getVehicleNumber()
                    .equalsIgnoreCase(vehicleNumber)) {

                ParkingSlot slot = ticket.getParkingSlot();

                System.out.println("\nVehicle Found");

                System.out.println("Vehicle Number : "
                        + vehicle.getVehicleNumber());

                System.out.println("Vehicle Type : "
                        + vehicle.getVehicleType());

                System.out.println("Ticket ID : "
                        + ticket.getTicketId());

                System.out.println("Status : "
                        + ticket.getTicketStatus());

                System.out.println("Floor : "
                        + slot.getParkingFloor().getFloorNumber());

                System.out.println("Slot ID : "
                        + slot.getSlotId());

                System.out.println("Entry Time : "
                        + ticket.getEntryDateTime());

                return;
            }
        }

        System.out.println("Vehicle is not currently parked.");
    }

    public void showRevenue() {

        System.out.println();

        System.out.println("<<<<< Revenue >>>>>");

        System.out.println("Total Revenue : ₹" + totalRevenue);
    }

    public void showDashboard() {

        System.out.println();

        System.out.println("<<<<< Dashboard >>>>>");

        System.out.println("Total Floors : "
                + floors.size());

        System.out.println("Available Slots : "
                + countSlots(SlotStatus.AVAILABLE));

        System.out.println("Occupied Slots : "
                + countSlots(SlotStatus.OCCUPIED));

        System.out.println("Reserved Slots : "
                + countSlots(SlotStatus.RESERVED));

        System.out.println("Waiting Vehicles : "
                + waitingQueue.size());

        System.out.println("Active Tickets : "
                + activeTickets.size());

        System.out.println("Reserved Tickets : "
                + reservedTickets.size());

        System.out.println("Total Revenue : ₹"
                + totalRevenue);
    }

    public void showAvailableSlots() {

        expireReservations();

        for (ParkingFloor floor : floors) {

            System.out.println("\n<<<<< Floor "
                    + floor.getFloorNumber()
                    + " >>>>>");

            for (SlotType slotType : SlotType.values()) {

                System.out.println("\n" + slotType + " Slots");

                boolean found = false;

                for (ParkingSlot slot : floor.getFloorMap().get(slotType)) {

                    if (slot.getSlotStatus() == SlotStatus.AVAILABLE) {

                        slot.displayDetails();

                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("No Available Slots.");
                }
            }
        }
    }

    public void showOccupiedSlots() {

        expireReservations();

        for (ParkingFloor floor : floors) {

            System.out.println("\n<<<<< Floor "
                    + floor.getFloorNumber()
                    + " >>>>>");

            for (SlotType slotType : SlotType.values()) {

                System.out.println("\n" + slotType + " Slots");

                boolean found = false;

                for (ParkingSlot slot : floor.getFloorMap().get(slotType)) {

                    if (slot.getSlotStatus() == SlotStatus.OCCUPIED) {

                        slot.displayDetails();

                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("No Occupied Slots.");
                }
            }
        }
    }

    public void showReservedSlots() {

        if (reservedTickets.isEmpty()) {

            System.out.println("No Reserved Vehicles.");

            return;
        }

        for (Ticket ticket : reservedTickets.values()) {

            ticket.displayDetails();

            System.out.println();
        }
    }

    public void showWaitingQueue() {

        if (waitingQueue.isEmpty()) {

            System.out.println("Waiting Queue Empty.");

            return;
        }

        System.out.println("\n<<<<< Waiting Queue >>>>>");

        for (Ticket ticket : waitingQueue) {

            ticket.displayDetails();

            System.out.println();
        }
    }

    public void showActiveTickets() {

        if (activeTickets.isEmpty()) {

            System.out.println("No Active Tickets.");

            return;
        }

        System.out.println("\n<<<<< Active Tickets >>>>>");

        for (Ticket ticket : activeTickets.values()) {

            ticket.displayDetails();

            System.out.println();
        }
    }
}
