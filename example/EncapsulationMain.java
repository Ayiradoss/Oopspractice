package org.example;

public class EncapsulationMain {
    public static void main(String[] args) {
        BikeDetails2 b = new BikeDetails2();

        System.out.println("Brand: " + b.getBrand());
        System.out.println("Top Speed: " + b.getTopSpeed());
        b.setBrand("Hero");
        b.setTopSpeed(120);
        System.out.println();
        System.out.println("Brand: " + b.getBrand());
        System.out.println("Top Speed: " + b.getTopSpeed());

        BikeDetails bd = new BikeDetails();
        System.out.println();
        bd.setColor("Black");
        System.out.println("Bikedetails 1 : Color : "+ bd.getColor());

        bd.setBlutooth(true);
        System.out.println("Bluethooth: "+bd.getBlutooth());
    }
}
