package jeu;

import java.util.Random;

public class Grid {
    private final char[][] grid;
    private final int size = 5;

    public Grid() {
        grid = new char[size][size];
        initializeGrid();
    }

    private void initializeGrid() {
        // Remplir avec des points
        for (int i = 0; i < size; i++)
            for (int j = 0; j < size; j++)
                grid[i][j] = '.';

        // Placer 5 débris aléatoirement
        Random rand = new Random();
        int placed = 0;
        while (placed < 5) {
            int x = rand.nextInt(size);
            int y = rand.nextInt(size);
            if (grid[x][y] == '.') {
                grid[x][y] = 'J';
                placed++;
            }
        }
    }

    public void display(int spaceshipX, int spaceshipY) {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (i == spaceshipX && j == spaceshipY) {
                    System.out.print("S ");
                } else {
                    System.out.print(grid[i][j] + " ");
                }
            }
            System.out.println();
        }
    }

    public boolean hasDebris(int x, int y) {
        return grid[x][y] == 'J';
    }

    public void removeDebris(int x, int y) {
        if (grid[x][y] == 'J') {
            grid[x][y] = '.';
        }
    }
}
