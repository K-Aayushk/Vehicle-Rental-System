package org.example.Vehicle;

public class Vehicle {
    private String vehicleType;
    private String vehicleBrand;
    private String vehicleName;

    public void setVehicleType(String vehicleType){
        this.vehicleType=vehicleType;
    }
    public void setVehicleBrand(String vehicleBrand){
        this.vehicleBrand=vehicleBrand;
    }
    public void setVehicleName(String vehicleName){
        this.vehicleName=vehicleName;
    }

    public String getInfo(){
         return "Type: "+this.vehicleType+ " Brand: "+this.vehicleBrand+" Name: "+this.vehicleName;
    }
}
