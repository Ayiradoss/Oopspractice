package org.example;


import org.example.HeroBike;
import org.example.HeroSplendor;

public class InheritanceMain {
    public static void main(String[] args) {
        HeroSplendor s = new HeroSplendor();
        s.start();
        s.brand();
        s.model();
        s.run();
        System.out.println();
        Bike h = new HeroSplendor();
        h.run();

    }
}