package com.example;

import java.time.LocalDate;
import java.util.List;

public class Solution {
    
    static List<Vehicle> vehicleList;

    public static void readContent() {
        vehicleList = Storage.readFile();
    }

    public static void task01() {
        System.out.println("Feladat 1 - benzinesek");
        vehicleList.forEach(vehicle -> {
            if (vehicle.fuel.equals("benzin")) {
                System.out.println(vehicle.toString());
            }
        });
    }

    public static void task02() {
        System.out.println("Feladat 2 - olcsóbb mint 1M");
        vehicleList.forEach(vehicle -> {
            if (vehicle.price < 1000000) {
                System.out.println(vehicle.toString());
            }
        });
    }
    
    public static void task03() {
        System.out.println("Feladat 3 - több mint 1 év a műszakija");
        vehicleList.forEach(vehicle -> {
            if (vehicle.permission.isAfter(LocalDate.now().plusYears(1))) {
                System.out.println(vehicle.toString());
            }
        });
    }

    public static void task04() {
        System.out.println("Feladat 4 - Honda");
        vehicleList.forEach(vehicle -> {
            if (vehicle.brand.equals("Honda")) {
                System.out.println(vehicle.toString());
            }
        });
    }
}
