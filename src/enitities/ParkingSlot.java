package enitities;

import enums.SlotStatus;
import enums.SlotType;

public class ParkingSlot {
    private int slotId;
    private SlotType slotType ;
    private SlotStatus slotStatus = SlotStatus.AVAILABLE;
    private Ticket activeTicket;
    private ParkingFloor parkingFloor;
    public ParkingSlot(int slotId, SlotType slotType){
        this.slotId = slotId;
        this.slotType = slotType;
        setSlotStatus(slotStatus);
    }

    public int getSlotId() {
        return slotId;
    }

    public ParkingFloor getParkingFloor() {
        return parkingFloor;
    }

    public void setParkingFloor(ParkingFloor parkingFloor) {
        this.parkingFloor = parkingFloor;
    }

    public Ticket getActiveTicket() {
        return activeTicket;
    }

    public void setActiveTicket(Ticket activeTicket) {
        this.activeTicket = activeTicket;
    }

    public SlotStatus getSlotStatus() {
        return slotStatus;
    }

    public SlotType getSlotType() {
        return slotType;
    }

    public void setSlotStatus(SlotStatus slotStatus) {
        if(slotStatus == null){
            throw new IllegalArgumentException("Invalid slot status");
        }
        this.slotStatus = slotStatus;
    }
    public void displayDetails(){
        System.out.println("Slot Details : ");
        System.out.println("Slot Id : "+ slotId);
        System.out.println("Slot type : "+slotType);
    }
}
