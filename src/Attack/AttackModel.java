package Attack;

import java.util.Random;


/*
  This is everything that is independent of the user interface
    only the game rules

   This is part of one of today's design patterns:
     Model-View-Controller,  or MVC

   In MVC, we partition programs that need to interact with a user
   into three components
   - Model:      domain logic, independent of the UI
   - View:       presents the model to the user (usually graphically)
   - Controller: receive and react to input from the user
 */

public class AttackModel {
    private Random random;
    private boolean[][] board;
    private int playerx;
    private int playery;
    private int hitPoints;

    public AttackModel(int boardSize) {
        hitPoints = 5;
        random = new Random();
        board = new boolean[boardSize][boardSize];
        for (int i = 0; i < boardSize; i++) {
            board[random.nextInt(boardSize)][random.nextInt(boardSize)] = true;
        }
        do {
            playerx = random.nextInt(boardSize);
            playery = random.nextInt(boardSize);
        } while(board[playerx][playery]);
    }

    public int getPlayerx() {
        return playerx;
    }

    public int getPlayery() {
        return playery;
    }

    public int getHitPoints() {
        return hitPoints;
    }

    public int getBoardSize() {
        return board.length;
    }

    private boolean inBounds(int x, int y) {
        return 0 <= x && x < getBoardSize() &&
                0 <= y && y < getBoardSize();
    }

    public boolean hasEnemy(int x, int y) {
        if(!inBounds(x, y)) return false;
        return board[x][y];
    }

    private boolean winFight() {
        return random.nextBoolean();
    }

    private void move(int dx, int dy) {
        if(!inBounds(playerx + dx, playery + dy) || hitPoints == 0) return;
        if(hasEnemy(playerx + dx, playery + dy)) {
            if(!winFight()) {
                hitPoints--;
                return;
            }
            board[playerx+dx][playery+dy] = false;
        }
        playerx += dx;
        playery += dy;


    }

    public void up() {
        move(0,-1);
    }

    public void down() {
        move(0,1);
    }

    public void left() {
        move(-1,0);
    }

    public void right() {
        move(1,0);
    }
}
