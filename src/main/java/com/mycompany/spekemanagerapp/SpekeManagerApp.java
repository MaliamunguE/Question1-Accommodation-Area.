/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.spekemanagerapp;

/**
 *
 * @author malia
 */
import java.util.Scanner;

public class SpekeManagerApp {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            Area gym = new GymArea();
            Area pool = new SwimmingArea();
            Area activeArea = gym;
            
            boolean running = true;
            
            while (running) {
                System.out.println("\n--- Accommodation Area Menu ---");
                System.out.println("S – Select active area (G = Gym, P = Swimming)");
                System.out.println("W – Add occupants");
                System.out.println("X – Remove occupants");
                System.out.println("Y – Switch ON light (1-3)");
                System.out.println("Z – Switch OFF light (1-3)");
                System.out.println("R – Report status");
                System.out.println("Q – Quit program");
                System.out.print("Enter command: ");
                String input = scanner.nextLine().trim().toUpperCase();
                
                switch (input) {
                    case "S":
                        System.out.print("Select area (G = Gym, P = Swimming): ");
                        String areaChoice = scanner.nextLine().trim().toUpperCase();
                        if (areaChoice.equals("G")) {
                            activeArea = gym;
                            System.out.println("Active area set to Gym.");
                        } else if (areaChoice.equals("P")) {
                            activeArea = pool;
                            System.out.println("Active area set to Swimming Pool.");
                        } else {
                            System.out.println("Invalid area. Please enter G or P.");
                        }
                        break;
                        
                    case "W":
                        int addCount = promptForInt(scanner, "Enter number of occupants to add: ");
                        activeArea.addOccupants(addCount);
                        System.out.println(addCount + " occupants added.");
                        break;
                        
                    case "X":
                        int removeCount = promptForInt(scanner, "Enter number of occupants to remove: ");
                        activeArea.removeOccupants(removeCount);
                        System.out.println(removeCount + " occupants removed (if possible).");
                        break;
                        
                    case "Y":
                        int lightOn = promptForLight(scanner, "Enter light number to switch ON (1-3): ");
                        activeArea.switchLightOn(lightOn);
                        System.out.println("Light " + lightOn + " turned ON.");
                        break;
                        
                    case "Z":
                        int lightOff = promptForLight(scanner, "Enter light number to switch OFF (1-3): ");
                        activeArea.switchLightOff(lightOff);
                        System.out.println("Light " + lightOff + " turned OFF.");
                        break;
                        
                    case "R":
                        System.out.println("\n--- STATUS REPORT ---");
                        System.out.println(activeArea.getStatus());
                        break;
                        
                    case "Q":
                        running = false;
                        System.out.println("Exiting program. Goodbye!");
                        break;
                        
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            }
        }
    }

    // Utility method: prompt for integer with validation
    private static int promptForInt(Scanner scanner, String message) {
        int value = -1;
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine();
            try {
                value = Integer.parseInt(input);
                if (value < 0) {
                    System.out.println("Please enter a non-negative integer.");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    // Utility method: prompt for light number (1–3)
    private static int promptForLight(Scanner scanner, String message) {
        int light = -1;
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine();
            try {
                light = Integer.parseInt(input);
                if (light < 1 || light > 3) {
                    System.out.println("Light number must be 1, 2, or 3.");
                } else {
                    return light;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a number between 1 and 3.");
            }
        }
    }
}

