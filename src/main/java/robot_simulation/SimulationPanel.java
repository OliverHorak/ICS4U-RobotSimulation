package robot_simulation;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class SimulationPanel extends Canvas {
    GraphicsContext sceneDrawer = this.getGraphicsContext2D();

    public static final double FIELD_WIDTH = 600;
    public static final double FIELD_HEIGHT = 300;
    private static final double MARGIN = 5;
    private double correction;

    // {x values, y values}: outline and centre line. Replace with your field's shape.
    private final double[][][] fieldLines = {
        {{0, FIELD_WIDTH, FIELD_WIDTH, 0}, {0, 0, FIELD_HEIGHT, FIELD_HEIGHT}},
        {{FIELD_WIDTH / 2, FIELD_WIDTH / 2}, {0, FIELD_HEIGHT}}
    };

    private final Robot robot;

    public SimulationPanel(Robot robot) {
        super(FIELD_WIDTH + 2 * MARGIN, FIELD_HEIGHT + 2 * MARGIN);
        this.robot = robot;
    }

    public void update () {
        double w = robot.getW();
        double l = robot.getL();

        if (robot.getXPos() - w < 0) {
            correction = -robot.getXVel()/4;
            robot.stopX();
            robot.setXVel(correction);
            robot.setXPos(w);
        } else if (robot.getXPos() + w > FIELD_WIDTH) {
            correction = -robot.getXVel()/4;
            robot.stopX();
            robot.setXVel(correction);
            robot.setXPos(FIELD_WIDTH - w);
        } else if (robot.getYPos() - l < 0) {
            correction = -robot.getYVel()/4;
            robot.stopY();
            robot.setYVel(correction);
            robot.setYPos(l);
        } else if (robot.getYPos() + l > FIELD_HEIGHT) {
            correction = -robot.getYVel()/4;
            robot.stopY();
            robot.setYVel(correction);
            robot.setYPos(FIELD_HEIGHT - l);
        }

        sceneDrawer.clearRect(0, 0, getWidth(), getHeight());
        sceneDrawer.setLineWidth(2);

        sceneDrawer.setStroke(Color.WHITE);
        for (double[][] line : fieldLines) {
            drawLines(line[0], line[1]);
        }

        int n = robot.robotPoints[0].length;
        double[] xs = new double[n];
        double[] ys = new double[n];
        for (int i = 0; i < n; i++) {
            xs[i] = robot.robotPoints[0][i] + robot.getXPos();
            ys[i] = robot.robotPoints[1][i] + robot.getYPos();
        }
        sceneDrawer.setStroke(Color.DEEPSKYBLUE);
        drawLines(xs, ys);
    }
    
    private void drawLines(double[] xs, double[] ys) {
        for (int i = 0; i < xs.length; i++) {
            int next = (i + 1) % xs.length;
            sceneDrawer.strokeLine(MARGIN + xs[i], MARGIN + FIELD_HEIGHT - ys[i], MARGIN + xs[next], MARGIN + FIELD_HEIGHT - ys[next]);
        }
    }
}