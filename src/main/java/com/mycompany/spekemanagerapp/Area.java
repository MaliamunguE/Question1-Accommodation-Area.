/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.spekemanagerapp;

/**
 *
 * @author malia
 */
// Base Area class
abstract class Area {
    protected String name;
    protected int occupants;
    protected boolean[] lights = new boolean[3]; // lights 1–3

    public Area(String name) {
        this.name = name;
        this.occupants = 0;
    }

    public void addOccupants(int n) {
        for (int i = 0; i < n; i++) {
            occupants++;
        }
    }

    public void removeOccupants(int n) {
        occupants = Math.max(0, occupants - n);
    }

    public void switchLightOn(int lightNum) {
        if (lightNum >= 1 && lightNum <= 3)
            lights[lightNum - 1] = true;
    }

    public void switchLightOff(int lightNum) {
        if (lightNum >= 1 && lightNum <= 3)
            lights[lightNum - 1] = false;
    }

    public String getStatus() {
        StringBuilder sb = new StringBuilder();
        sb.append("Area: ").append(name).append("\n");
        sb.append("Occupants: ").append(occupants).append("\n");
        sb.append("Lights: ");
        for (int i = 0; i < lights.length; i++) {
            sb.append("[").append(i + 1).append(": ").append(lights[i] ? "ON" : "OFF").append("] ");
        }
        return sb.toString();
    }
}

