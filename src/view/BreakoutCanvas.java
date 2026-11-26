package view;

import acm.graphics.GCanvas;
import acm.graphics.GOval;
import acm.graphics.GRect;
import model.Ball;
import model.Paddle;
import util.Constants;

import java.awt.Color;

public class BreakoutCanvas {
    private GCanvas canvas;
    private GRect paddleRect;
    private GOval ballOval;

    public BreakoutCanvas(GCanvas canvas, Paddle paddle, Ball ball) {
        this.canvas = canvas;
        setupBackground();
        setupPaddle(paddle);
        setupBall(ball);
    }

    private void setupBackground() {
        GRect background = new GRect(0, 0, Constants.CANVAS_WIDTH, Constants.CANVAS_HEIGHT);
        background.setFilled(true);
        background.setColor(Color.BLACK);
        canvas.add(background);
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

    public void updatePaddle(Paddle paddle) {
        paddleRect.setLocation(paddle.getX(), paddle.getY());
    }

    public void updateBall(Ball ball) {
        ballOval.setLocation(ball.getX(), ball.getY());
    }
}