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
import java.util.ArrayList;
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
    private GLabel statusLabel;
    private Map<Brick, GRect> brickRects;

    public BreakoutCanvas(GCanvas canvas, Paddle paddle, Ball ball, List<Brick> bricks, int initialLives, int highScore) {
        this.canvas = canvas;
        this.brickRects = new HashMap<>();

        setupBackground();
        setupHUD(initialLives, highScore);
        setupBricks(bricks);
        setupPaddle(paddle);
        setupBall(ball);
        setupStatusLabel();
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
        canvas.add(scoreLabel, Constants.SCORE_LABEL_X, Constants.HUD_TEXT_Y);

        highScoreLabel = new GLabel("High Score: " + highScore);
        highScoreLabel.setColor(Color.YELLOW);
        highScoreLabel.setFont("SansSerif-BOLD-16");
        canvas.add(highScoreLabel, Constants.HIGH_SCORE_LABEL_X, Constants.HUD_TEXT_Y);

        livesLabel = new GLabel("Lives: " + initialLives);
        livesLabel.setColor(Color.WHITE);
        livesLabel.setFont("SansSerif-BOLD-16");
        canvas.add(livesLabel, Constants.CANVAS_WIDTH - Constants.LIVES_LABEL_RIGHT_MARGIN, Constants.HUD_TEXT_Y);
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
        ballOval = new GOval(ball.getX(), ball.getY(), Constants.BALL_DIAMETER, Constants.BALL_DIAMETER);
        ballOval.setFilled(true);
        ballOval.setColor(Color.WHITE);
        canvas.add(ballOval);
    }

    private void setupStatusLabel() {
        statusLabel = new GLabel("");
        statusLabel.setColor(Color.WHITE);
        statusLabel.setFont("SansSerif-BOLD-24");
        canvas.add(statusLabel);
        showMessage("PRESS SPACE TO START");
    }

    public void showMessage(String text) {
        statusLabel.setLabel(text);
        double x = (Constants.CANVAS_WIDTH - statusLabel.getWidth()) / 2.0;
        double y = Constants.CANVAS_HEIGHT / 2.0 + Constants.STATUS_MESSAGE_Y_OFFSET;
        statusLabel.setLocation(x, y);
        statusLabel.setVisible(true);
    }

    public void hideMessage() {
        statusLabel.setVisible(false);
    }

    public void removeBrick(Brick brick) {
        GRect rect = brickRects.remove(brick);
        if (rect != null) {
            canvas.remove(rect);
        }
    }

    public void resetBricks(List<Brick> bricks) {
        List<GRect> oldRects = new ArrayList<>(brickRects.values());
        for (int i = 0; i < oldRects.size(); i++) {
            canvas.remove(oldRects.get(i));
        }
        brickRects.clear();
        setupBricks(bricks);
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