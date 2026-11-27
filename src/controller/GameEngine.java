package controller;

import acm.program.GraphicsProgram;
import model.Ball;
import model.Brick;
import model.GameState;
import model.Paddle;
import util.Constants;
import util.HighScoreStorage;
import util.InMemoryScoreStorage;
import view.BreakoutCanvas;

import java.awt.Color;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

public class GameEngine extends GraphicsProgram {
    private Paddle paddle;
    private Ball ball;
    private List<Brick> bricks;
    private BreakoutCanvas view;
    private HighScoreStorage scoreStorage;

    private boolean leftPressed = false;
    private boolean rightPressed = false;
    private boolean ballLaunched = false;
    private GameState gameState;

    private int lives;
    private int score;
    private int highScore;
    private int remainingBricks;

    public static void main(String[] args) {
        new GameEngine().start(args);
    }

    @Override
    public void init() {
        setSize(Constants.CANVAS_WIDTH, Constants.CANVAS_HEIGHT);

        scoreStorage = new InMemoryScoreStorage();
        highScore = scoreStorage.loadHighScore();
        lives = Constants.INITIAL_LIVES;
        score = 0;
        gameState = GameState.START;

        paddle = new Paddle();
        ball = new Ball(paddle);
        bricks = new ArrayList<>();
        createBricks();
        remainingBricks = bricks.size();

        view = new BreakoutCanvas(getGCanvas(), paddle, ball, bricks, lives, highScore);
        addKeyListeners();
    }

    private void createBricks() {
        Color[] rowColors = {
                Color.RED,
                Color.ORANGE,
                Color.YELLOW,
                Color.GREEN,
                Color.CYAN
        };
        int[] rowPoints = {50, 40, 30, 20, 10};

        double totalBricksWidth = Constants.BRICKS_PER_ROW * Constants.BRICK_WIDTH
                + (Constants.BRICKS_PER_ROW - 1) * Constants.BRICK_GAP;
        double startX = (Constants.CANVAS_WIDTH - totalBricksWidth) / 2.0;

        for (int row = 0; row < Constants.BRICK_ROWS; row++) {
            Color color = rowColors[row % rowColors.length];
            int points = rowPoints[row % rowPoints.length];

            for (int col = 0; col < Constants.BRICKS_PER_ROW; col++) {
                double x = startX + col * (Constants.BRICK_WIDTH + Constants.BRICK_GAP);
                double y = Constants.BRICK_TOP_OFFSET + row * (Constants.BRICK_HEIGHT + Constants.BRICK_GAP);
                bricks.add(new Brick(x, y, Constants.BRICK_WIDTH, Constants.BRICK_HEIGHT, color, points));
            }
        }
    }

    private void resetGame() {
        lives = Constants.INITIAL_LIVES;
        score = 0;
        ballLaunched = false;
        gameState = GameState.START;

        paddle.reset();
        ball.resetOnPaddle(paddle);

        bricks.clear();
        createBricks();
        remainingBricks = bricks.size();

        view.resetBricks(bricks);
        view.updateScore(score);
        view.updateLives(lives);
        view.updatePaddle(paddle);
        view.updateBall(ball);
        view.showMessage("PRESS SPACE TO START");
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
        if (gameState == GameState.GAME_OVER || gameState == GameState.VICTORY || gameState == GameState.PAUSED) {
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
            checkBrickCollisions();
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

    private void checkBrickCollisions() {
        double diameter = ball.getRadius() * 2;

        for (int i = 0; i < bricks.size(); i++) {
            Brick brick = bricks.get(i);

            if (brick.isDestroyed()) {
                continue;
            }

            boolean overlapsX = ball.getX() + diameter >= brick.getX()
                    && ball.getX() <= brick.getX() + brick.getWidth();
            boolean overlapsY = ball.getY() + diameter >= brick.getY()
                    && ball.getY() <= brick.getY() + brick.getHeight();

            if (overlapsX && overlapsY) {
                double overlapLeft = (ball.getX() + diameter) - brick.getX();
                double overlapRight = (brick.getX() + brick.getWidth()) - ball.getX();
                double overlapTop = (ball.getY() + diameter) - brick.getY();
                double overlapBottom = (brick.getY() + brick.getHeight()) - ball.getY();

                double minOverlapX = Math.min(overlapLeft, overlapRight);
                double minOverlapY = Math.min(overlapTop, overlapBottom);

                if (minOverlapX < minOverlapY) {
                    ball.reverseX();
                } else {
                    ball.reverseY();
                }

                brick.destroy();
                remainingBricks--;
                view.removeBrick(brick);

                score += brick.getPoints();
                view.updateScore(score);

                if (score > highScore) {
                    highScore = score;
                    scoreStorage.saveHighScore(highScore);
                    view.updateHighScore(highScore);
                }

                if (remainingBricks == 0) {
                    gameState = GameState.VICTORY;
                    ball.setVx(0);
                    ball.setVy(0);
                    view.showMessage("YOU WIN! - PRESS R TO RESTART");
                }

                break;
            }
        }
    }

    private void checkBottomFall() {
        if (ball.getY() > Constants.CANVAS_HEIGHT) {
            lives--;
            view.updateLives(lives);

            if (lives > 0) {
                ballLaunched = false;
                ball.resetOnPaddle(paddle);
                view.showMessage("LIFE LOST! PRESS SPACE");
            } else {
                gameState = GameState.GAME_OVER;
                ball.setVx(0);
                ball.setVy(0);
                view.showMessage("GAME OVER - PRESS R TO RESTART");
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
        } else if (code == KeyEvent.VK_SPACE && !ballLaunched
                && (gameState == GameState.START || gameState == GameState.PLAYING)) {
            gameState = GameState.PLAYING;
            ballLaunched = true;
            ball.launch();
            view.hideMessage();
        } else if (code == KeyEvent.VK_P) {
            if (gameState == GameState.PLAYING && ballLaunched) {
                gameState = GameState.PAUSED;
                view.showMessage("PAUSED - PRESS P TO RESUME");
            } else if (gameState == GameState.PAUSED) {
                gameState = GameState.PLAYING;
                view.hideMessage();
            }
        } else if (code == KeyEvent.VK_R) {
            resetGame();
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