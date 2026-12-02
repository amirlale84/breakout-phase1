package model;

import java.awt.Color;

public class Brick {
    private double x;
    private double y;
    private double width;
    private double height;
    private Color color;
    private int points;
    private boolean destroyed;

    public Brick(double x, double y, double width, double height, Color color, int points) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
        this.points = points;
        this.destroyed = false;
    }

    public int hit() {
        if (destroyed) {
            return 0;
        }
        this.destroyed = true;
        return points;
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

    public Color getColor() {
        return color;
    }

    public int getPoints() {
        return points;
    }

    public boolean isDestroyed() {
        return destroyed;
    }
}