package enitities;

import enums.VehicleType;

public class Vehicle {
    private int vehicleId;
    private String vehicleNumber;
    private VehicleType vehicleType;

    public Vehicle(int vehicleId, String vehicleNumber, VehicleType vehicleType){
        this.vehicleId = vehicleId;
        this.vehicleType = vehicleType;
        this.vehicleNumber = vehicleNumber;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleNumber(String vehicleNumber) {
        if(vehicleNumber == null || vehicleNumber.trim().isEmpty()){
            throw new IllegalArgumentException("Invalid Vehicle Number");
        }
        this.vehicleNumber = vehicleNumber;
    }
}
