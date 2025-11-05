package org.example;

class HeroBike extends Bike {
    void brand() {
        System.out.println("Brand: Hero");
    }
    @Override
    void run() {
        System.out.println("Hero Bike running smoothly at 100km/h");
    }
}


