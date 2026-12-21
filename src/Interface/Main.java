package Interface;


public class Main {
    public static void main(String[] args) {

        Circle c = new Circle(5);
        Rectangle r = new Rectangle(10, 5);

        c.display();
        System.out.println("Circle Area: " + c.area());

        r.display();
        System.out.println("Rectangle Area: " + r.area());
    }
}
