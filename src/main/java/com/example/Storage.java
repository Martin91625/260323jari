package com.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Storage {
    
    public static List<Vehicle> readFile() {
        try {
            return tryReadFile();
        } catch (FileNotFoundException e) {
            System.err.println(e.getMessage());
            return null;
        }
    }
    private static List<Vehicle> tryReadFile() throws FileNotFoundException{
        List<Vehicle> vehicleList = new ArrayList<>();    
        File file = new File("jaribt.txt");
        Scanner sc = new Scanner(file); 

        while (sc.hasNextLine()) {
            String[] row = sc.nextLine().split(":");
            Vehicle v = new Vehicle();

            v.setPlate(row[0]);
            v.setBrand(row[1]);
            v.setYear(Integer.parseInt(row[2]));
            v.setFuel(row[3]);
            v.setPrice(Integer.parseInt(row[4]));
            boolean hasClimate = false;
            if(row[5].equals("1")) {
                hasClimate = true;
            }
            v.setClimate(hasClimate);
            v.setPermission(LocalDate.parse(row[6]));
            
            vehicleList.add(v);
        }

        
        sc.close();
        return vehicleList;

    }
}
