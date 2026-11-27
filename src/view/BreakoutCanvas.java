package view;

import acm.graphics.GCanvas;
import acm.graphics.GLabel;
import acm.graphics.GLine;
import acm.graphics.GOval;
import acm.graphics.GRect;
import model.Ball;
import model.Brick;
import model.Paddle;
import util.Constants;

import java.awt.Color;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BreakoutCanvas {
    private GCanvas canvas;
    private GRect paddleRect;
    private GOval ballOval;
    private GLabel scoreLabel;
    private GLabel highScoreLabel;
    private GLabel livesLabel;
    private Map<Brick, GRect> brickRects;

    public BreakoutCanvas(GCanvas canvas, Paddle paddle, Ball ball, List<Brick> bricks, int initialLives, int highScore) {
        this.canvas = canvas;
        this.brickRects = new HashMap<>();

        setupBackground();
        setupHUD(initialLives, highScore);
        setupBricks(bricks);
        setupPaddle(paddle);
        setupBall(ball);
    }

    private void setupBackground() {
        GRect background = new GRect(0, 0, Constants.CANVAS_WIDTH, Constants.CANVAS_HEIGHT);
        background.setFilled(true);
        background.setColor(Color.BLACK);
        canvas.add(background);
    }

    private void setupHUD(int initialLives, int highScore) {
        GLine divider = new GLine(0, Constants.HUD_HEIGHT, Constants.CANVAS_WIDTH, Constants.HUD_HEIGHT);
        divider.setColor(Color.GRAY);
        canvas.add(divider);

        scoreLabel = new GLabel("Score: 0");
        scoreLabel.setColor(Color.WHITE);
        scoreLabel.setFont("SansSerif-BOLD-16");
        canvas.add(scoreLabel, 20, 24);

        highScoreLabel = new GLabel("High Score: " + highScore);
        highScoreLabel.setColor(Color.YELLOW);
        highScoreLabel.setFont("SansSerif-BOLD-16");
        canvas.add(highScoreLabel, 330, 24);

        livesLabel = new GLabel("Lives: " + initialLives);
        livesLabel.setColor(Color.WHITE);
        livesLabel.setFont("SansSerif-BOLD-16");
        canvas.add(livesLabel, Constants.CANVAS_WIDTH - 110, 24);
    }

    private void setupBricks(List<Brick> bricks) {
        for (int i = 0; i < bricks.size(); i++) {
            Brick brick = bricks.get(i);
            GRect rect = new GRect(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
            rect.setFilled(true);
            rect.setColor(brick.getColor());
            canvas.add(rect);
            brickRects.put(brick, rect);
        }
    }

    private void setupPaddle(Paddle paddle) {
        paddleRect = new GRect(paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight());
        paddleRect.setFilled(true);
        paddleRect.setColor(Color.CYAN);
        canvas.add(paddleRect);
    }

    private void setupBall(Ball ball) {
        double diameter = ball.getRadius() * 2;
        ballOval = new GOval(ball.getX(), ball.getY(), diameter, diameter);
        ballOval.setFilled(true);
        ballOval.setColor(Color.WHITE);
        canvas.add(ballOval);
    }

    public void removeBrick(Brick brick) {
        GRect rect = brickRects.remove(brick);
        if (rect != null) {
            canvas.remove(rect);
        }
    }

    public void updatePaddle(Paddle paddle) {
        paddleRect.setLocation(paddle.getX(), paddle.getY());
    }

    public void updateBall(Ball ball) {
        ballOval.setLocation(ball.getX(), ball.getY());
    }

    public void updateScore(int score) {
        scoreLabel.setLabel("Score: " + score);
    }

    public void updateHighScore(int highScore) {
        highScoreLabel.setLabel("High Score: " + highScore);
    }

    public void updateLives(int lives) {
        livesLabel.setLabel("Lives: " + lives);
    }
}