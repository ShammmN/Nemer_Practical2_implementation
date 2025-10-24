/*
* Name: Nemer_Practical2_Implementation 
* Purpose: Create a default circle and a specified circle, then display the specified circle's information, 
*and check if the circles overlap, are inside each other, or a point is inside a circle.
* Programmer: Sham Nemer
* Date: 10 / 24 / 2025
*/ 

// Creating the main class
public class JavaPractical2 {

// Creating the main method that will run the program and display the output
  public static void main(String[] args) {

   Circle2D c1 = new Circle2D(2, 2, 5.5);

   System.out.println("Area is " + c1.getArea());

   System.out.println("Perimeter is " + c1.getPerimeter());

   System.out.println(c1.contains(3, 3));

   System.out.println(c1.contains(new Circle2D(4, 5, 10.5)));

   System.out.println(c1.overlaps(new Circle2D(3, 5, 2.3)));

 }

}
// Creating the Circle2D class with the x, y, and radius attributes
class Circle2D {
  private double x;
  private double y;
  private double radius;

// Creating the default no args constructor that use the default values of x, y, and radius to create the default circle
  public Circle2D() {
    this.x = 0;
    this.y = 0;
    this.radius = 1;
  }
// Creating the constructor with specified values to create the specified circle
  public Circle2D(double x, double y, double radius) {
    this.x = x;
    this.y = y;
    this.radius = radius;
  }
// Creating the getter methods for x, y, radius
  public double getX() {
    return x;
  }
  
  public double getY() {
    return y;
  }
  
  public double getRadius() {
    return radius;
  }

// Creating the methods to calculate area, perimeter
  public double getArea() {
    return Math.PI * radius * radius;
  }
  
  public double getPerimeter() {
    return 2 * Math.PI * radius;
  }

// Creating the method to check if a point is inside the circle using distance formula
  public boolean contains(double x, double y) {
    double distance = Math.sqrt(Math.pow(this.x - x, 2) + Math.pow(this.y - y, 2));
    return distance < radius;
  }
// Creating the method to check if a circle is inside the other circle using distance formula
  public boolean contains(Circle2D circle) {
    double distance = Math.sqrt(Math.pow(this.x - circle.x, 2) + Math.pow(this.y - circle.y, 2));
    return distance + circle.radius < this.radius;
  }
// Creating the method to check if the two circles overlap using distance formula
  public boolean overlaps(Circle2D circle) {
    double distance = Math.sqrt(Math.pow(this.x - circle.x, 2) + Math.pow(this.y - circle.y, 2));
    return distance < this.radius + circle.radius && distance < Math.abs(this.radius - circle.radius);
  }
}
