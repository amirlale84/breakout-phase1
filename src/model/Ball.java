package model;

import util.Constants;

public class Ball {
    private double x;
    private double y;
    private double vx;
    private double vy;
    private double radius;

    public Ball(Paddle paddle) {
        this.radius = Constants.BALL_RADIUS;
        resetOnPaddle(paddle);
    }

    public void resetOnPaddle(Paddle paddle) {
        this.x = paddle.getX() + (paddle.getWidth() / 2.0) - radius;
        this.y = paddle.getY() - Constants.BALL_DIAMETER;
        this.vx = 0;
        this.vy = 0;
    }

    public void launch() {
        double angle = Math.toRadians(Constants.LAUNCH_ANGLE);
        this.vx = Constants.BALL_SPEED * Math.sin(angle);
        this.vy = -Constants.BALL_SPEED * Math.cos(angle);
    }

    public void move() {
        x = x + vx;
        y = y + vy;
    }

    public void reverseX() {
        vx = -vx;
    }

    public void reverseY() {
        vy = -vy;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getVx() {
        return vx;
    }

    public double getVy() {
        return vy;
    }

    public void setVx(double vx) {
        this.vx = vx;
    }

    public void setVy(double vy) {
        this.vy = vy;
    }

    public double getRadius() {
        return radius;
    }

    public void bounceOffPaddle(Paddle paddle) {
        double paddleCenter = paddle.getX() + paddle.getWidth() / 2.0;
        double ballCenter = x + radius;
        double deltaX = ballCenter - paddleCenter;
        double halfWidth = paddle.getWidth() / 2.0;
        double offset = deltaX / halfWidth;
        offset = Math.max(-1.0, Math.min(1.0, offset));

        double angle = offset * Math.toRadians(Constants.MAX_BOUNCE_ANGLE);
        double speed = Math.hypot(vx, vy);

        this.vx = speed * Math.sin(angle);
        this.vy = -Math.abs(speed * Math.cos(angle));
    }
}