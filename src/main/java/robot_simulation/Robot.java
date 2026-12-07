package robot_simulation;

import java.util.ArrayList;

public class Robot {
    private final int length;
    private final int width;
    private final int height;
    private final double homeX;
    private final double homeY;
    private double dir = 0;
    private double xVelLevel = 0;
    private double yVelLevel = 0;
    private double xVel;
    private double yVel;
    private double xPos;
    private double yPos;
    private double w;
    private double l;
    private static final double MAX_SPEED = 16;
    private static final double RESPONSE = 0.02;
    private final double coastingFrictionPercentage;
    private final ArrayList<Object> contents = new ArrayList<>();
    
    public double[][] robotPoints;
    
    public Robot(int length, int width, int height, double homeX, double homeY, double coastingFrictionPercentage){
        this.length = length;
        this.width = width;
        this.height = height;
        this.homeX = homeX;
        this.homeY = homeY;
        xPos = homeX;
        yPos = homeY;
        this.w = width / 2.0;
        this.l = length / 2.0;
        this.coastingFrictionPercentage = coastingFrictionPercentage;
        robotPoints = new double[][] {{-w, -w, w, w}, {-l, l, l, -l}};
    }

    public Robot(){
        this(30,30,20,0 + 30/2,0 + 30/2, 0.05);
    }

    public void addVelocity(double speed, String velocityDirection){
        switch (velocityDirection) {
            case "west" -> xVelLevel -= speed;
            case "east" -> xVelLevel += speed;
            case "north" -> yVelLevel += speed;
            case "south" -> yVelLevel -= speed;
            default -> {}
        }
    }

    public void reset(){
        this.stopX();
        this.stopY();
        xPos = homeX;
        yPos = homeY;
    }

    public void stepPhysics(){
        double xTarget = MAX_SPEED * Math.tanh(xVelLevel / 2);
        double yTarget = MAX_SPEED * Math.tanh(yVelLevel / 2);

        xVel += (xTarget - xVel) * RESPONSE;
        yVel += (yTarget - yVel) * RESPONSE;
        xPos += xVel;
        yPos += yVel;
        if (Math.abs(xVelLevel) < 0.000001) xVelLevel = 0;
        if (Math.abs(yVelLevel) < 0.000001) yVelLevel = 0;
        if (Math.abs(xVel) < 0.01 && xTarget == 0) xVel = 0;
        if (Math.abs(yVel) < 0.01 && yTarget == 0) yVel = 0;
    }

    public void coastX(){xVel *= 1 - coastingFrictionPercentage;}
    public void coastY(){yVel *= 1 - coastingFrictionPercentage;}

    public void stopX(){
        xVel=0;
        xVelLevel=0;
    }

    public void stopY(){
        yVel=0;
        yVelLevel=0;
    }

    public int getLength() {return length;}
    public int getWidth() {return width;}
    public int getHeight() {return height;}
    public double getXPos() {return xPos;}
    public double getYPos() {return yPos;}
    public double getXVel() {return xVel;}
    public double getYVel() {return yVel;}
    public String getDir() {
        if (xVel>0&&yVel>0) {return "North-East";}
        else if (xVel>0&&yVel<0) {return "South-East";}
        else if (xVel<0&&yVel<0) {return "South-West";}
        else if (xVel<0&&yVel>0) {return "North-West";}
        else if (xVel<0&&yVel==0) {return "West";}
        else if (xVel==0&&yVel>0) {return "North";}
        else if (xVel>0&&yVel==0) {return "East";}
        else if (xVel==0&&yVel<0) {return "South";}
        else {return "0";}
    }
    public double getL() {return l;}
    public double getW() {return w;}
    public void setXPos(double xPos) {this.xPos = xPos;}
    public void setYPos(double yPos) {this.yPos = yPos;}
    public void setXVel (double xVel) {this.xVel = xVel;}
    public void setYVel (double yVel) {this.yVel = yVel;}
    public void setXVelLevel (double xVelLevel) {this.xVelLevel = xVelLevel;}
    public void setYVelLevel (double yVelLevel) {this.yVelLevel = yVelLevel;}

    public String getStatus() {
        if(xVel == 0 && yVel == 0) return "Stopped";
        else return "Moving";
    }
}
