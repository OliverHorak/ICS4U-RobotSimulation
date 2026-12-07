package robot_simulation;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.HPos;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class RobotGUI extends Application {
    private static final String PANEL_STYLE = "-fx-background-color: #2e2e2e; -fx-text-fill: #D9D9D9; -fx-border-color: #979797; -fx-border-radius: 4px; -fx-background-radius: 4px; -fx-border-width: 1px;";
    private static final String PRESSED_STYLE = PANEL_STYLE + " -fx-background-color: #232323;";

    private final Robot robot5024 = new Robot();
    private Font defaultFont;
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Robot Simulator");

        defaultFont = Font.loadFont(getClass().getResourceAsStream("/fonts/Lato.ttf"), 14.00);

        Button resetButton = new Button("Reset");
        resetButton.setFont(defaultFont);
        resetButton.setStyle(PANEL_STYLE);
        resetButton.setPrefSize(100,45);
        resetButton.addEventFilter(MouseEvent.MOUSE_PRESSED, e -> { resetButton.setStyle(PRESSED_STYLE); });
        resetButton.addEventFilter(MouseEvent.MOUSE_RELEASED, e -> { resetButton.setStyle(PANEL_STYLE); });

        Button northButton = new Button("North");
        northButton.setFont(defaultFont);
        northButton.setStyle(PANEL_STYLE);
        northButton.setPrefSize(185,70);
        northButton.addEventFilter(MouseEvent.MOUSE_PRESSED, e -> { northButton.setStyle(PRESSED_STYLE); });
        northButton.addEventFilter(MouseEvent.MOUSE_RELEASED, e -> { northButton.setStyle(PANEL_STYLE); });

        Button southButton = new Button("South");
        southButton.setFont(defaultFont);
        southButton.setStyle(PANEL_STYLE);
        southButton.setPrefSize(185,70);
        southButton.addEventFilter(MouseEvent.MOUSE_PRESSED, e -> { southButton.setStyle(PRESSED_STYLE); });
        southButton.addEventFilter(MouseEvent.MOUSE_RELEASED, e -> { southButton.setStyle(PANEL_STYLE); });

        Button eastButton = new Button("East");
        eastButton.setFont(defaultFont);
        eastButton.setStyle(PANEL_STYLE);
        eastButton.setPrefSize(100,80);
        eastButton.addEventFilter(MouseEvent.MOUSE_PRESSED, e -> { eastButton.setStyle(PRESSED_STYLE); });
        eastButton.addEventFilter(MouseEvent.MOUSE_RELEASED, e -> { eastButton.setStyle(PANEL_STYLE); });

        Button westButton = new Button("West");
        westButton.setFont(defaultFont);
        westButton.setStyle(PANEL_STYLE);
        westButton.setPrefSize(100,80);
        westButton.addEventFilter(MouseEvent.MOUSE_PRESSED, e -> { westButton.setStyle(PRESSED_STYLE); });
        westButton.addEventFilter(MouseEvent.MOUSE_RELEASED, e -> { westButton.setStyle(PANEL_STYLE); });

        Label robotStatus = new Label("Robot Status:");
        robotStatus.setFont(defaultFont);
        robotStatus.setStyle(PANEL_STYLE + " -fx-padding: 12px;");
        robotStatus.setAlignment(Pos.TOP_LEFT);
        robotStatus.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

        Label robotPos = new Label("X:\nY:\nDir:");
        robotPos.setFont(defaultFont);
        robotPos.setStyle(PANEL_STYLE + " -fx-padding: 8px;");
        robotPos.setAlignment(Pos.BOTTOM_CENTER);
        robotPos.setPrefSize(100, 80);

        SimulationPanel field = new SimulationPanel(robot5024);

        resetButton.setOnAction(e -> {
            robot5024.reset();
            field.update();
        });
        northButton.setOnAction(e ->{robot5024.addVelocity(5, "north");});
        eastButton.setOnAction(e ->{robot5024.addVelocity(5, "east");});
        southButton.setOnAction(e ->{robot5024.addVelocity(5, "south");});
        westButton.setOnAction(e ->{robot5024.addVelocity(5, "west");});

        // 3 columns x 4 rows, adding up to 1080 x 720
        GridPane grid = new GridPane();
        grid.setPrefSize(1080, 720);
        grid.setStyle("-fx-background-color: #1e1e1e;");
        for (double width : new double[] {140, 800, 140}) {
            grid.getColumnConstraints().add(new ColumnConstraints(width));
        }
        for (double height : new double[] {90, 420, 110, 100}) {
            grid.getRowConstraints().add(new RowConstraints(height));
        }

        grid.add(resetButton, 0, 0);
        GridPane.setHalignment(resetButton, HPos.LEFT);
        GridPane.setValignment(resetButton, VPos.TOP);
        grid.add(northButton, 1, 0);
        GridPane.setHalignment(northButton, HPos.CENTER);
        GridPane.setValignment(northButton, VPos.TOP);
        grid.add(robotPos, 2, 0);
        GridPane.setHalignment(robotPos, HPos.RIGHT);
        GridPane.setValignment(robotPos, VPos.TOP);
        grid.add(westButton, 0, 1);
        GridPane.setHalignment(westButton, HPos.LEFT);
        GridPane.setValignment(westButton, VPos.CENTER);
        grid.add(field, 1, 1);
        GridPane.setHalignment(field, HPos.CENTER);
        GridPane.setValignment(field, VPos.CENTER);
        grid.add(eastButton, 2, 1);
        GridPane.setHalignment(eastButton, HPos.RIGHT);
        GridPane.setValignment(eastButton, VPos.CENTER);
        grid.add(southButton, 1, 2);
        GridPane.setHalignment(southButton, HPos.CENTER);
        GridPane.setValignment(southButton, VPos.CENTER);
        grid.add(robotStatus, 1, 3);
        GridPane.setHalignment(robotStatus, HPos.CENTER);
        GridPane.setValignment(robotStatus, VPos.BOTTOM);

        AnimationTimer physics = new AnimationTimer() {
            private long last = 0;

            @Override
            public void handle(long now) {
                if (now - last < 1000000000L / 30) {
                    return;
                }
                last = now;
                
                if (northButton.isPressed()) robot5024.addVelocity(5, "north"); else if (!southButton.isPressed()) {robot5024.setYVelLevel(0);robot5024.coastY();}
                if (southButton.isPressed()) robot5024.addVelocity(5, "south"); else if (!northButton.isPressed()) {robot5024.setYVelLevel(0);robot5024.coastY();}
                if (eastButton.isPressed()) robot5024.addVelocity(5, "east"); else if (!westButton.isPressed()) {robot5024.setXVelLevel(0);robot5024.coastX();}
                if (westButton.isPressed()) robot5024.addVelocity(5, "west"); else if(!eastButton.isPressed()) {robot5024.setXVelLevel(0);robot5024.coastX();}

                robot5024.stepPhysics();
                field.update();
                robotStatus.setText("Robot Status: " + robot5024.getStatus());
                robotPos.setText("X: " + robot5024.getXPos() + "\nY: " + robot5024.getYPos() + "\nDir: " + robot5024.getDir());
            }
        };

        Scene scene = new Scene(grid, 1080, 720);
        primaryStage.setScene(scene);
        primaryStage.show();
        physics.start();
    }
    /*RobotGUI.java
    Robot 5024 = new Robot
    Button north
    north.xPos = middle
    north.yPos = top
    Button south
    south.xPos = middle
    south.yPos = bottom middle
    Button east
    north.xPos = right
    north.yPos = middle
    Button west
    north.xPos = left
    north.yPos = middle
    Button reset
    north.xPos = left
    north.yPos = top
    Panel robotStatus
    robotStatus.xPos = middle
    robotStatus.yPos = bottom
    Panel robotPos
    robotPos.xPos = right
    robotPos.yPos = top
    EVENT west equals pressed
    5024.addVelocity 1,west
    end EVENT
    EVENT east equals pressed
    5024.addVelocity 1,east
    end EVENT
    EVENT north equals pressed
    5024.addVelocity 1,north
    end EVENT
    EVENT south equals pressed
    5024.addVelocity 1,south
    end EVENT
    WHILE reset button is not pressed
    robotStatus.println(Robot.Status)
    robotPos.println(Robot.xPos)
    robotPos.println(Robot.yPos)
    robotPos.println(Robot.dir)
    5024.stepPhysics
    SimulationPanel.update
    end WHILE
    IF resetButton equals pressed
    5024.reset
    end IF
     */
}
