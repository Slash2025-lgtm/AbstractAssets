package com.pluralsight;
import com.pluralsight.Loader;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        while (true) {
            display();
            options();
        }

    }

    public static void display() {
        System.out.println("=== Menu ===");
        System.out.println("\t1: Houses");
        System.out.println("\t2: Vehicles");
        System.out.println("\t3: Close Program");
        System.out.print("Please Enter a number: ");
    }

    public static void options() {
        Scanner keyboard = new Scanner(System.in);
        String selected = keyboard.nextLine();

        switch (selected) {
            case "1":
                System.out.print("\n\n=== HOUSES ===");
                displayInfo("Houses");
                break;
            case "2":
                System.out.print("=== VEHICLES ===");
                displayInfo("Vehicles");
                break;
            case "3":
                System.out.println("=== EXITING ===");
                System.exit(0);
                break;
            default:
                System.out.println("you entered a invalid character... Ending program...");
        }
    }

    public static void displayInfo(String type) {
        ArrayList<Asset> infoList = new Loader().loadAssets(type);
        System.out.println();
        if (type.equals("Houses")) {
            for (Asset house : infoList) {
                if (house instanceof House) {
                    System.out.println(house);
                }
            }
        } else {
            for (Asset vehicle : infoList) {
                if (vehicle instanceof Vehicle) {
                    System.out.println(vehicle);
                }
            }
        }

        System.out.println();
    }
}

