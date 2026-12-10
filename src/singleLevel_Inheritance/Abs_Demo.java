package singleLevel_Inheritance;
	abstract class Shape
		{
		String colour;
		Shape(String colour){
			this.colour=colour;
		}
		
		void getColour() {
			System.out.println("Colour is:"+colour);
		}
	}
	

class Circle extends Shape{
	
		double radius;
	
		Circle(double radius,String colour)
		{
		this.radius=radius;
		super(colour);
		}
			

		void getRadius() {
			System.out.println("Radius is:"+radius);
		}
}
public class Abs_Demo {
	public static void main(String args[]) {
		Circle obj1= new Circle(5.2,"Red");
		
		obj1.getColour();
		obj1.getRadius();
	}
}

