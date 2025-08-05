package com.java.robot;

public class Main {
    public static void main(String[] args) {
        RobotNG robot = new RobotNG(0, 0, "NORD");
        System.out.println(robot);

        robot.avancer(3); // avance de 3 pas
        System.out.println(robot);

        robot.tournerGauche(); // tourne à gauche (-> OUEST)
        robot.avancer();
        System.out.println(robot);

        robot.reculer(); // avance dans la direction EST (opposé à OUEST)
        System.out.println(robot);
    }
}