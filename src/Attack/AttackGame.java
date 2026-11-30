package Attack;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/*
  This class is a jumble of three things:
  - The view
  - The controller
  - The application
      (top-level component that creates the M, V and C and ties them together
       has a main method)

   MVC(A)
 */

public class AttackGame extends JPanel implements KeyListener {
    // JPanel sounds view relevant, KeyListener sounds like controller
    private AttackModel model;
    private static final int BOARD_SIZE = 10;
    private static final int SQUARE_SIZE = 50;

    public AttackGame() {
        model = new AttackModel(BOARD_SIZE);
        setPreferredSize(new Dimension(BOARD_SIZE*SQUARE_SIZE, BOARD_SIZE*SQUARE_SIZE));
    }

    @Override
    protected void paintComponent(Graphics g) { // View
        super.paintComponent(g);
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if(model.getPlayerx() == i && model.getPlayery() == j) {
                    int shade = (int)(model.getHitPoints()*51);
                    g.setColor(new Color(0,shade,0));
                }
                else if(model.hasEnemy(i,j))
                    g.setColor(Color.RED);
                else
                    g.setColor(Color.WHITE);
                g.fillRect(i*SQUARE_SIZE, j*SQUARE_SIZE, SQUARE_SIZE, SQUARE_SIZE);
            }
        }
    }

    @Override
    public void keyPressed(KeyEvent e) { // Controller
        switch(e.getKeyCode()) {
            /*
               Bad idea:
                 check here if moving would put us OOB,
                  and only otherwise tell the model to move

                 bad idea because it is the *model*'s responsibility to know
                 what is OOB and what isn't

                 if I want to make another controller,
                  I have to duplicate part of the game rules there
                 violation of:
                  - OCP
                  - HCLC: the game rules are scattered all over the place,
                          instead of being gathered in model
             */
            case(KeyEvent.VK_UP) -> model.up();
            case(KeyEvent.VK_DOWN) -> model.down();
            case(KeyEvent.VK_LEFT) -> model.left();
            case(KeyEvent.VK_RIGHT) -> model.right();
        }
        repaint();
    }

    // Interface segregation principle :(
    @Override
    public void keyTyped(KeyEvent e) { }
    @Override
    public void keyReleased(KeyEvent e) {}

    static void main() { // application
        JFrame frame = new JFrame("Attack!!!!");
        AttackGame attack = new AttackGame();
        frame.add(attack);

//        JButton myButton = new JButton("Dangerous button don't click");
//        frame.add(myButton,BorderLayout.SOUTH);

//        myButton.addActionListener(e -> IO.println("NOOOO!!!!!" + e)); // also observer pattern, with the button as observable

        frame.pack();
        frame.addKeyListener(attack); // observer pattern: the keylistener we defined
          // subscribes to keyboard events in the window (aka frame)
        frame.setVisible(true);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

    }
}
