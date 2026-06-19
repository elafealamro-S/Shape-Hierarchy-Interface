/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author emma
 */
public class Test {
    public static void main(String args[]) {
        // create shapes 
        Point point = new Point(7, 11);
        Circle circle = new Circle(3.5, 22, 8);
        Cylinder cylinder = new Cylinder(10, 3.3, 10, 10);

        Shape arrayOfShapes[] = new Shape[3]; //create Shape array 
        // aim arrayOfShapes[ 0 ] at subclass Point object
        arrayOfShapes[0] = point;
        // aim arrayOfShapes[ 1 ] at subclass Circle object 
        arrayOfShapes[1] = circle;
        // aim arrayOfShapes[ 2 ] at subclass Cylinder object
        arrayOfShapes[2] = cylinder;

        // get name and String representation of each shape 
        System.out.printf("%s: %s\n%s: %s\n%s: %s\n",
                point.getName(), point, circle.getName(), circle, cylinder.getName(),
                cylinder);

        // get name, area and volume of each shape in arrayOfShapes 
        for (Shape shape : arrayOfShapes) {
            System.out.printf("\n\n%s: %s\nArea =%.2f\nVolume = %.2f\n",
                    shape.getName(), shape, shape.area(), shape.volume());
        } 
    } 
}
