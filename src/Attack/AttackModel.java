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
    boolean[][] board;
    int playerx;
    int playery;

    public AttackModel(int boardSize) {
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

    private void move(int dx, int dy) {
        if(!inBounds(playerx + dx, playery + dy)) return;
        playerx += dx;
        playery += dy;
        if(hasEnemy(playerx, playery))
            board[playerx][playery] = false;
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
