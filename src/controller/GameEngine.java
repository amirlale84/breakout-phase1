package controller;

import acm.program.GraphicsProgram;
import model.Ball;
import model.Paddle;
import util.Constants;
import view.BreakoutCanvas;

import java.awt.event.KeyEvent;

public class GameEngine extends GraphicsProgram {
    private Paddle paddle;
    private Ball ball;
    private BreakoutCanvas view;

    private boolean leftPressed = false;
    private boolean rightPressed = false;
    private boolean ballLaunched = false;
    private boolean gameOver = false;
    private int lives;

    public static void main(String[] args) {
        new GameEngine().start(args);
    }

    @Override
    public void init() {
        setSize(Constants.CANVAS_WIDTH, Constants.CANVAS_HEIGHT);
        lives = Constants.INITIAL_LIVES;
        paddle = new Paddle();
        ball = new Ball(paddle);
        view = new BreakoutCanvas(getGCanvas(), paddle, ball, lives);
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
        if (gameOver) {
            return;
        }

        if (leftPressed) {
            paddle.moveLeft();
        }
        if (rightPressed) {
            paddle.moveRight();
        }

        if (!ballLaunched) {
            ball.resetOnPaddle(paddle);
        } else {
            ball.move();
            checkWallCollisions();
            checkPaddleCollision();
            checkBottomFall();
        }
    }

    private void checkWallCollisions() {
        double diameter = ball.getRadius() * 2;

        if (ball.getX() <= 0) {
            ball.setX(0);
            ball.reverseX();
        }
        if (ball.getX() + diameter >= Constants.CANVAS_WIDTH) {
            ball.setX(Constants.CANVAS_WIDTH - diameter);
            ball.reverseX();
        }
        if (ball.getY() <= Constants.HUD_HEIGHT) {
            ball.setY(Constants.HUD_HEIGHT);
            ball.reverseY();
        }
    }

    private void checkPaddleCollision() {
        double diameter = ball.getRadius() * 2;

        boolean overlapsX = ball.getX() + diameter >= paddle.getX()
                && ball.getX() <= paddle.getX() + paddle.getWidth();
        boolean overlapsY = ball.getY() + diameter >= paddle.getY()
                && ball.getY() <= paddle.getY() + paddle.getHeight();

        if (ball.getVy() > 0 && overlapsX && overlapsY) {
            ball.setY(paddle.getY() - diameter);
            ball.bounceOffPaddle(paddle);
        }
    }

    private void checkBottomFall() {
        if (ball.getY() > Constants.CANVAS_HEIGHT) {
            lives--;
            view.updateLives(lives);

            if (lives > 0) {
                ballLaunched = false;
                ball.resetOnPaddle(paddle);
            } else {
                gameOver = true;
                ball.setVx(0);
                ball.setVy(0);
            }
        }
    }

    private void renderGame() {
        view.updatePaddle(paddle);
        view.updateBall(ball);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_LEFT) {
            leftPressed = true;
        } else if (code == KeyEvent.VK_RIGHT) {
            rightPressed = true;
        } else if (code == KeyEvent.VK_SPACE && !ballLaunched && !gameOver) {
            ballLaunched = true;
            ball.launch();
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