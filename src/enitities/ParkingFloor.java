package enitities;

import enums.SlotType;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingFloor {
    private final int floorNumber;
    Map<SlotType, List<ParkingSlot>> floorMap;
    public ParkingFloor(int floorNumber){
        this.floorNumber = floorNumber;
        this.floorMap = new HashMap<>();
        floorMap.put(SlotType.BIKE, new ArrayList<>());
        floorMap.put(SlotType.CAR, new ArrayList<>());
        floorMap.put(SlotType.EV, new ArrayList<>());
        floorMap.put(SlotType.TRUCK, new ArrayList<>());
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public Map<SlotType, List<ParkingSlot>> getFloorMap() {
        return floorMap;
    }

    public void setFloorMap(Map<SlotType, List<ParkingSlot>> floorMap) {
        this.floorMap = floorMap;
    }
}
