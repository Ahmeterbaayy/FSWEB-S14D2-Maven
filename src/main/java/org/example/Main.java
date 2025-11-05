package org.example;

import org.example.model.*;
import org.example.model.enums.*;

public class Main {
    public static void main(String[] args) {
        // Creating individual components for the bedroom
        Wall wall1 = new Wall("North");
        Wall wall2 = new Wall("South");
        Wall wall3 = new Wall("East");
        Wall wall4 = new Wall("West");

        Ceiling ceiling = new Ceiling(280, PaintColor.WHITE);

        Bed bed = new Bed("Modern", 2, 50, 2, 1);

        Lamp lamp = new Lamp(LampType.NEON, true, 75);

        Wardrobe wardrobe = new Wardrobe(120, 200, 45.5);

        Carpet carpet = new Carpet(200, 150, PaintColor.RED);

        // Creating the bedroom with all components
        Bedroom bedroom = new Bedroom("Master Bedroom", wall1, wall2, wall3, wall4,
                                    ceiling, bed, lamp, wardrobe, carpet);

        // Testing all functionalities with improved design
        System.out.println("=== Testing Room/Bedroom Inheritance Design ===\n");

        // Test Room functionality
        System.out.println("Testing Room as a base class:");
        Room genericRoom = new Room("Generic Room", wall1, wall2, wall3, wall4, ceiling);
        genericRoom.createRoom();

        System.out.println("\n" + "=".repeat(50) + "\n");

        // Test Bedroom functionality (which extends Room)
        System.out.println("Testing Bedroom as a specialized Room:");
        bedroom.setupBedroom();

        System.out.println("\n" + "=".repeat(50) + "\n");

        // Test individual component access through inheritance
        System.out.println("Testing component access through inheritance:");
        System.out.println("Bedroom Name: " + bedroom.getName()); // From Room
        System.out.println("Wall 1 Direction: " + bedroom.getWall1().getDirection()); // From Room
        System.out.println("Ceiling Height: " + bedroom.getCeiling().getHeight()); // From Room

        // Test bedroom-specific components
        System.out.println("\nBedroom-specific components:");
        System.out.println("Bed Pillows: " + bedroom.getBed().getPillows());
        System.out.println("Lamp Style: " + bedroom.getLamp().getStyle());
        System.out.println("Wardrobe Weight: " + bedroom.getWardrobe().getWeight());
        System.out.println("Carpet Color: " + bedroom.getCarpet().getColor());

        System.out.println("\n=== Inheritance Design Successfully Implemented and Tested ===");
    }
}