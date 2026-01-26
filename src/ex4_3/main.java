package ex4_3;

public class main {
    public static void main(String[] args) {
        Point2D p2 = new Point2D(1.5f, 2.5f);
        System.out.println("Point2D: " + p2.toString());

        Point3D p3 = new Point3D(1.0f, 2.0f, 3.0f);
        System.out.println("Point3D: " + p3.toString());

        p3.setXYZ(4.0f, 5.0f, 6.0f);
        float[] coords = p3.getXYZ();
        System.out.println("New Point3D: (" + coords[0] + "," + coords[1] + "," + coords[2] + ")");
    }
}