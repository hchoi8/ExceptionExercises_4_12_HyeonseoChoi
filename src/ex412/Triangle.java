package ex412;

public class Triangle {
    private final double side1;
    private final double side2;
    private final double side3;

    public Triangle(double side1, double side2, double side3) {
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    // Returns true iff all three triangle inequalities hold; otherwise throws.
    public boolean checkSides() throws IllegalTriangleSideException {
        boolean ok = (side1 + side2 > side3) &&
                (side2 + side3 > side1) &&
                (side1 + side3 > side2);
        if (!ok) {
            throw new IllegalTriangleSideException(
                    String.format("Invalid sides: %.3f, %.3f, %.3f — violate triangle inequality.",
                            side1, side2, side3)
            );
        }
        return true;
    }

    @Override
    public String toString() {
        return String.format("Triangle(%.3f, %.3f, %.3f)", side1, side2, side3);
    }
}
