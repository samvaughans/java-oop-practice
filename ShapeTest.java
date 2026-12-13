public class ShapeTest {
    public static void main(String[] args) {
        Shape c = new Circle(2);
        Shape r = new Rectangle(3, 4);
        System.out.println(c.area());
        System.out.println(r.area());
    }
}
