package ex412;

public class TriangleApp {
    public static void main(String[] args) {
        Triangle[] samples = {
                new Triangle(3, 4, 5),   // valid
                new Triangle(1, 2, 3),   // invalid (1+2 ≯ 3)
                new Triangle(5, 10, 4)   // invalid (5+4 ≯ 10)
        };

        for (Triangle t : samples) {
            try {
                boolean ok = t.checkSides();
                System.out.println(t + " is valid? " + ok);
            } catch (IllegalTriangleSideException e) {
                System.out.println(t + " is NOT valid: " + e.getMessage());
            }
        }
    }
}
