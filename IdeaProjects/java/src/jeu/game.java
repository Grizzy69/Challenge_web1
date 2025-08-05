package jeu;

import java.util.Scanner;

public class game {
    private Grid grid;
    private Spaceship ship;
    private int moves;

    public game() {
        grid = new Grid();
        ship = new Spaceship();
        moves = 0;
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);

        while (moves < 20) {
            System.out.println("\nMoves: " + moves + "/20, Score: " + ship.getScore());
            grid.display(ship.getX(), ship.getY());
            System.out.print("Enter move (U/D/L/R): ");
            char move = scanner.next().toUpperCase().charAt(0);

            ship.move(move);
            if (grid.hasDebris(ship.getX(), ship.getY())) {
                ship.collectDebris();
                grid.removeDebris(ship.getX(), ship.getY());
            }

            moves++;
        }

        System.out.println("Game Over! Final score: " + ship.getScore());
        scanner.close();
    }

    public static void main(String[] args) {
        game game = new game();
        game.start();
    }
}