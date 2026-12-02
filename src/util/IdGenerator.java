package util;

public class IdGenerator {
    private static int vehicleId = 1;
    private static int ticketId = 1;
    private static int slotId = 1;
    private static int floorNo = 0;
    public static int vehicleIdGenerator(){
        return vehicleId++;
    }
    public static int slotIdGenerator(){
        return slotId++;
    }
    public static int ticketIdGenerator(){
        return ticketId++;
    }
    public static int floorNoGenerator(){
        return floorNo++;
    }
}
