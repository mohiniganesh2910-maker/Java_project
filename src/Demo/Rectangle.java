//Write a class Rectangle with properties width and height with necessary methods 
package Demo;

class Rectangle1 {

    double width;
    double height;

    
    public Rectangle1(double width, double height) {
        this.width = width;
        this.height = height;
    }

    void SetWidth(double width) {
        this.width = width;
    }

    void setHeight(double height) {
        this.height = height;
    }

    void getWidth() {
        System.out.println("Width of rectangle is: " + width);
    }

    void getHeight() {
        System.out.println("Height of rectangle is: " + height);
    }
}

public class Rectangle {

    public static void main(String args[]) {

        Rectangle1 r1 = new Rectangle1(15.2, 10.2);

        r1.getWidth();
        r1.getHeight();

        r1.SetWidth(12.5);
        r1.setHeight(10.5);

        r1.getWidth();
        r1.getHeight();
    }
}
