/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author emma
 */
public class Circle extends Point {
    private double radius;

    // no-argument constructor 
    public Circle() {
    // implicit call to superclass constructor here 
        radius = 0;
    }
    // constructor 

    public Circle(double circleRadius, int xCoordinate, int yCoordinate) {
        super(xCoordinate, yCoordinate); // call superclass constructor 
        radius = circleRadius;
    }    
   

    // get radius of Circle 
    public double getRadius() {
        return radius;
    }

    // calculate area of Circle 
    public double area() {
        return Math.PI * radius * radius;
    }
    
    public double volume(){
        return 0.0;
    }

    // convert Circle to a String represention 
    public String toString() {
        return String.format("Center = %s; Radius = %f", super.toString(), radius);
    }

    // return shape name 
    public String getName() {
        return "Circle";
    }
}
