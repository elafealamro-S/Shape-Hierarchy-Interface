/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author emma
 */
public class Point implements Shape {
     private int x, y; // coordinates of the Point 
    
    // no-argument constructor 
    public Point() {
        x = 0;
        y = 0;
    }
    
    // constructor 
    public Point(int xCoordinate, int yCoordinate) {
        x = xCoordinate;
        y = yCoordinate;
    }


    // get x coordinate 
    public int getX() {
        return x;
    }

    // get y coordinate 
    public int getY() {
        return y;
    }

    // convert point into String representation 
    public String toString() {
        return String.format("[%d, %d]", x, y);
    }
    
    // calculate area 
    public double area() {
        return 0.0;
    }

    // calculate volume 
    public double volume() {
        return 0.0;
    }

    // return shape name 
    public String getName() { 
    return "Point";
    }
}
