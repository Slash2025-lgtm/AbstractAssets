package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;

public class House extends Asset {
    protected String address;
    protected int condition, squareFoot, lotSize;

    public House(String description, String dateAcquired, double originalCost, String address, int condition, int squareFoot, int lotSize) {
        super(description, dateAcquired, originalCost);
        this.address = address;
        this.condition = condition;
        this.squareFoot = squareFoot;
        this.lotSize = lotSize;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getCondition() {
        return condition;
    }

    public void setCondition(int condition) {

        this.condition = condition;
    }

    public int getSquareFoot() {
        return squareFoot;
    }

    public void setSquareFoot(int squareFoot) {
        this.squareFoot = squareFoot;
    }

    public int getLotSize() {
        return lotSize;
    }

    public void setLotSize(int lotSize) {
        this.lotSize = lotSize;
    }

    @Override
    public double getValue() {
        double value = 0;
        double amount = 0;

        if (condition == 1) {
            amount = 180;
        } else if (condition == 2) {
            amount = 130;
        } else if (condition == 3) {
            amount = 90;
        } else {
            amount = 80;
        }

        int i = 0;
        while (i < squareFoot) {
            value += amount;
            i++;
        }
        i = 0;
        while (i < lotSize) {
            value += 0.25;
            i++;
        }

        return value;
    }

    @Override
    public String toString() {

        return "Address:  " + address +
                "\nCondition: " + condition +
                "\nSquare Foot: " + squareFoot +
                "\nLot Size: " + lotSize +
                "\nOriginal Cost: " + getOriginalCost() + "\n";
    }
}
