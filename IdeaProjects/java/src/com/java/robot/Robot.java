package com.java.robot;

public class Robot {
    protected int x, y;
    protected String direction; // "NORD", "EST", "SUD", "OUEST"

    public Robot(int x, int y, String direction) {
        this.x = x;
        this.y = y;
        this.direction = direction;
    }

    public void avancer() {
        switch (direction) {
            case "NORD": y++; break;
            case "SUD": y--; break;
            case "EST": x++; break;
            case "OUEST": x--; break;
        }
    }

    public void tournerDroite() {
        switch (direction) {
            case "NORD": direction = "EST"; break;
            case "EST": direction = "SUD"; break;
            case "SUD": direction = "OUEST"; break;
            case "OUEST": direction = "NORD"; break;
        }
    }

    public String toString() {
        return "(" + x + ", " + y + ") vers " + direction;
    }
}
