package view;

import acm.graphics.GCanvas;
import acm.graphics.GRect;
import model.Paddle;
import util.Constants;

import java.awt.Color;

public class BreakoutCanvas {
    private GCanvas canvas;
    private GRect paddleRect;

    public BreakoutCanvas(GCanvas canvas, Paddle paddle) {
        this.canvas = canvas;
        setupBackground();
        setupPaddle(paddle);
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

    public void updatePaddle(Paddle paddle) {
        paddleRect.setLocation(paddle.getX(), paddle.getY());
    }
}