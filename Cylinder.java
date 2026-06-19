/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author emma
 */
public class Cylinder extends Circle {
    
    private double height; // height of Cylinder 
   // no-argument constructor 

    public Cylinder() {
   // implicit call to superclass constructor here 
        height = 0;
    }
    // constructor 

    public Cylinder(double cylinderHeight, double cylinderRadius,
            int xCoordinate, int yCoordinate) {
        // call superclass constructor 
        super(cylinderRadius, xCoordinate, yCoordinate);
        height = cylinderHeight;
    }
    // get height of Cylinder 
    public double getHeight() {
        return height;
    }

    // calculate area of Cylinder (i.e., surface area
    public double area() {
        return 2 * super.area() + 2 * Math.PI * super.getRadius() * height;
    }

    // calculate volume of Cylinder 
    public double volume() {
        return super.area() * height;
    }

    // convert Cylinder to a String representation 
    public String toString() {
        return String.format("%s; Height = %f", super.toString(), height);
    }
    
    // return shape name 
    public String getName() {
        return "Cylinder";
    } 
}
