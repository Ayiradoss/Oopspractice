package org.example;

public class PolyRideMain {
    public static void main(String args[])
    {
        PolyBike pb = new PolyBike();
        pb.start();
        PolyBike sc =  new Scooter();
        sc.start();
    }
}
