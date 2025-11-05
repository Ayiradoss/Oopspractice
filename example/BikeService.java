package org.example;

public class BikeService {
    void service(String brand) {
        System.out.println("Servicing " + brand + " bike");
    }

    void service(String brand, int times) {
        System.out.println("Servicing " + brand + " bike " + times + " times");
    }

    void service(String brand, boolean wash) {
        System.out.println("Servicing " + brand + " bike. Wash: " + wash);
    }
}
