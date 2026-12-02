package enitities;

import enums.TicketStatus;

import java.time.LocalDateTime;
import java.util.Date;

public class Ticket {
    private int ticketId;
    private LocalDateTime entryDateTime;
    private LocalDateTime exitDateTime;
    private LocalDateTime reservationTime;
    private double amount;
    private TicketStatus ticketStatus = TicketStatus.ACTIVE;
    private Vehicle vehicle;
    private ParkingSlot parkingSlot;
    public Ticket(int ticketId, Vehicle vehicle, ParkingSlot parkingSlot){
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        setParkingSlot(parkingSlot);
    }

    public int getTicketId() {
        return ticketId;
    }

    public TicketStatus getTicketStatus() {
        return ticketStatus;
    }

    public LocalDateTime getEntryDateTime() {
        return entryDateTime;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setEntryDateTime(LocalDateTime entryDateTime) {
        this.entryDateTime = entryDateTime;
    }

    public LocalDateTime getExitDateTime() {
        return exitDateTime;
    }

    public void setExitDateTime(LocalDateTime exitDateTime) {
        this.exitDateTime = exitDateTime;
    }

    public ParkingSlot getParkingSlot() {
        return parkingSlot;
    }

    public LocalDateTime getReservationTime() {
        return reservationTime;
    }

    public void setReservationTime(LocalDateTime reservationTime) {
        this.reservationTime = reservationTime;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }
    public void setParkingSlot(ParkingSlot parkingSlot){
        this.parkingSlot = parkingSlot;
    }

    public void setTicketStatus(TicketStatus ticketStatus) {
        if(ticketStatus == null){
            throw new IllegalArgumentException("Invalid ticket");
        }
        this.ticketStatus = ticketStatus;
    }
    public void displayDetails(){
        System.out.println("Ticket Details : ");
        if(ticketStatus == TicketStatus.EXITED){
            System.out.println("Ticket Id : "+ ticketId);
            System.out.println("Vehicle Number : "+getVehicle().getVehicleId());
            System.out.println("Vehicle Type : "+ getVehicle().getVehicleType());
            System.out.println("Slot Id : "+parkingSlot.getSlotId());
            System.out.println("Solt Type : "+parkingSlot.getSlotType());
            System.out.println("Ticket status : "+ticketStatus);
            System.out.println("Entry Time : "+ entryDateTime);
            System.out.println("Exit Time : "+exitDateTime);
            System.out.println("Parking Fee : $" + amount);

        }
        else{
            System.out.println("Ticket Id : "+ ticketId);
            System.out.println("Vehicle Number : "+getVehicle().getVehicleNumber());
            System.out.println("Vehicle Type : "+ getVehicle().getVehicleType());
            System.out.println("Slot Id : "+parkingSlot.getSlotId());
            System.out.println("Solt Type : "+parkingSlot.getSlotType());
            System.out.println("Ticket status : "+ticketStatus);
            System.out.println("Entry Time : "+ entryDateTime);
        }
    }
}
