package org.example;

interface BikeFeatures {
    void abs();
    void engineType();

    default void fuelType() {
        System.out.println("Most bikes use Petrol");
    }
}
