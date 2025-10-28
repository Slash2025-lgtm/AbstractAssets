package com.pluralsight;

import java.io.*;
import java.util.ArrayList;

public class Loader {
    public ArrayList<Asset> assets = new ArrayList<>();

    public ArrayList<Asset> loadAssets(String key) {
        try {
            FileReader fileReader = new FileReader("src/main/resources/" +  key + ".csv");
            BufferedReader bufReader = new BufferedReader(fileReader);

            String input;
            while ((input = bufReader.readLine()) != null) {
                String[] infoHolder = input.split("[|]");
                String desc = infoHolder[0];
                String date = infoHolder[1];
                double ogCost = Double.parseDouble(infoHolder[2]);
                if (infoHolder[0].equals("House")) {
                    String address = infoHolder[3];
                    int condition = Integer.parseInt(infoHolder[4]);
                    int squareFoot = Integer.parseInt(infoHolder[5]);
                    int lotSize = Integer.parseInt(infoHolder[6]);

                    assets.add(new House(desc, date, ogCost, address, condition, squareFoot, lotSize));
                } else {
                    String makeModel = infoHolder[3];
                    int year = Integer.parseInt(infoHolder[4]);
                    int odometer = Integer.parseInt(infoHolder[5]);

                    assets.add(new Vehicle(desc, date, ogCost, makeModel, year, odometer));
                }
            }

        } catch (IOException e) {

        }
        return assets;
    }
}
