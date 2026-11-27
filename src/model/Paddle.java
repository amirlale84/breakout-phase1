package model;

import util.Constants;

public class Paddle {
    private double x;
    private double y;
    private double width;
    private double height;
    private double speed;

    public Paddle() {
        this.width = Constants.PADDLE_WIDTH;
        this.height = Constants.PADDLE_HEIGHT;
        this.speed = Constants.PADDLE_SPEED;
        reset();
    }

    public void reset() {
        this.x = (Constants.CANVAS_WIDTH - this.width) / 2.0;
        this.y = Constants.PADDLE_Y;
    }

    public void moveLeft() {
        x = x - speed;
        if (x < 0) {
            x = 0;
        }
    }

    public void moveRight() {
        x = x + speed;
        double maxX = Constants.CANVAS_WIDTH - width;
        if (x > maxX) {
            x = maxX;
        }
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
}