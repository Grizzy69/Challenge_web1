package jeu;

public class Spaceship {
    private int x, y;
    private int score;

    public Spaceship() {
        x = 0;
        y = 0;
        score = 0;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getScore() { return score; }

    public void move(char direction) {
        switch (direction) {
            case 'U': if (x > 0) x--; break;
            case 'D': if (x < 4) x++; break;
            case 'L': if (y > 0) y--; break;
            case 'R': if (y < 4) y++; break;
        }
    }

    public void collectDebris() {
        score++;
    }
}