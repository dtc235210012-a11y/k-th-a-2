public class TestCircleCylinder {
    public static void main(String[] args) {

        System.out.println("===== Circle =====");
        Circle circle1 = new Circle();
        System.out.println(circle1);

        Circle circle2 = new Circle(5.0);
        System.out.println(circle2);

        Circle circle3 = new Circle(3.5, "blue");
        System.out.println(circle3);

        System.out.println();

        System.out.println("===== Cylinder =====");
        Cylinder cylinder1 = new Cylinder();
        System.out.println(cylinder1);

        Cylinder cylinder2 = new Cylinder(4.0);
        cylinder2.setHeight(10);
        System.out.println(cylinder2);

        Cylinder cylinder3 = new Cylinder(3.5, "green", 8.0);
        System.out.println(cylinder3);
    }
}