package org.example;

public class AbstractMain {
    public static void main(String[] args) {
        // Bike b = new Bike();
        //we can't create object for abstract class

        AbBike hero = new AbHeroBike();

        hero.brandName();
        hero.mileage();
        hero.wheels();

    }
}
