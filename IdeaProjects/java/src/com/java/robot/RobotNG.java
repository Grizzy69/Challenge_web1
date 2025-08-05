package com.java.robot;

public class RobotNG extends Robot {

    public RobotNG(int x, int y, String direction) {
        super(x, y, direction);
    }

    public void tournerGauche() {
        for (int i = 0; i < 3; i++) {
            tournerDroite();
        }
    }

    public void avancer(int n) {
        for (int i = 0; i < n; i++) {
            super.avancer();
        }
    }

    public void reculer() {
        // inverser temporairement la direction
        String ancienneDirection = direction;
        switch (direction) {
            case "NORD": direction = "SUD"; break;
            case "SUD": direction = "NORD"; break;
            case "EST": direction = "OUEST"; break;
            case "OUEST": direction = "EST"; break;
        }
        super.avancer(); // avancer d’un pas dans la direction opposée
        direction = ancienneDirection; // restaurer
    }
}