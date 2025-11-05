package org.example;

public class BikeDetails extends Bike{
    private static String color;
    private boolean blutooth;

    public void setBlutooth(boolean blutooth)
    {
        this.blutooth = blutooth;
    }

    public boolean getBlutooth()
    {
        return blutooth;
    }
    public void setColor(String color)
    {
        this.color = color;
    }
    public String getColor()
    {
        return color;
    }

}
