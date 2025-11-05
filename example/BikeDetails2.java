package org.example;

public class BikeDetails2 extends Bike {
    private String brand;
    private int topSpeed;

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setTopSpeed(int topSpeed) {
        if (topSpeed > 0)
            this.topSpeed = topSpeed;
        else
            System.out.println("Invalid speed");
    }

    public String getBrand() {
        return brand;
    }

    public int getTopSpeed() {
        return topSpeed;
    }
}
