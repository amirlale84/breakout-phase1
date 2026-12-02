package util;

public class Constants {

    private Constants() {
    }

    public static final int CANVAS_WIDTH = 800;
    public static final int CANVAS_HEIGHT = 600;
    public static final int HUD_HEIGHT = 35;

    public static final int FPS = 60;
    public static final double TICK_DELAY = 1000.0 / FPS;

    public static final double PADDLE_WIDTH = 100;
    public static final double PADDLE_HEIGHT = 15;
    public static final double PADDLE_Y = 545;
    public static final double PADDLE_SPEED = 8;

    public static final double BALL_RADIUS = 8;
    public static final double BALL_DIAMETER = BALL_RADIUS * 2;
    public static final double BALL_SPEED = 6.0;
    public static final double LAUNCH_ANGLE = 30.0;

    public static final int INITIAL_LIVES = 3;
    public static final double MAX_BOUNCE_ANGLE = 60.0;

    public static final int BRICK_ROWS = 5;
    public static final int BRICKS_PER_ROW = 8;
    public static final double BRICK_WIDTH = 85;
    public static final double BRICK_HEIGHT = 25;
    public static final double BRICK_GAP = 6;
    public static final double BRICK_TOP_OFFSET = 60;
    public static final int BRICK_POINTS = 100;

    public static final double HUD_TEXT_Y = 24;
    public static final double SCORE_LABEL_X = 20;
    public static final double HIGH_SCORE_LABEL_X = 330;
    public static final double LIVES_LABEL_RIGHT_MARGIN = 110;
    public static final double STATUS_MESSAGE_Y_OFFSET = 30;
}