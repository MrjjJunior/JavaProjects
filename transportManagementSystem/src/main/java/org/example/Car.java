package org.example;

public class Car extends Vehicle{

    String fuelType;
    Car(String name, int speed, String fuelType) {
        super(name, speed);

        if (fuelType.toLowerCase().equals("desiel")) {
            this.fuelType = fuelType;
        } else if(fuelType.toLowerCase().equals("petrol")) {
            this.fuelType = fuelType;
        } else {
            System.out.println("UnKnown fuel type");
        }

    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    @Override
    public void calculateOperationCost() {

    }
}
