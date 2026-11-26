package controller;

import acm.program.GraphicsProgram;
import model.Paddle;
import util.Constants;
import view.BreakoutCanvas;

import java.awt.event.KeyEvent;

public class GameEngine extends GraphicsProgram {
    private Paddle paddle;
    private BreakoutCanvas view;

    private boolean leftPressed = false;
    private boolean rightPressed = false;

    public static void main(String[] args) {
        new GameEngine().start(args);
    }

    @Override
    public void init() {
        setSize(Constants.CANVAS_WIDTH, Constants.CANVAS_HEIGHT);
        paddle = new Paddle();
        view = new BreakoutCanvas(getGCanvas(), paddle);
        addKeyListeners();
    }

    @Override
    public void run() {
        while (true) {
            updateGame();
            renderGame();
            pause(Constants.TICK_DELAY);
        }
    }

    private void updateGame() {
        if (leftPressed) {
            paddle.moveLeft();
        }
        if (rightPressed) {
            paddle.moveRight();
        }
    }

    private void renderGame() {
        view.updatePaddle(paddle);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_LEFT) {
            leftPressed = true;
        } else if (code == KeyEvent.VK_RIGHT) {
            rightPressed = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_LEFT) {
            leftPressed = false;
        } else if (code == KeyEvent.VK_RIGHT) {
            rightPressed = false;
        }
    }
}