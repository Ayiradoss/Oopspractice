package org.example;

abstract class AbBike {
    abstract void brandName();
    abstract void mileage();

    void wheels() {
        System.out.println("All bikes have 2 wheels");
    }
}
