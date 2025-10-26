public class RoomDimension {
    private double length;
    private double width;

    // Constructor to initialize length and width
    public RoomDimension(double length, double width) {
        this.length = length;
        this.width = width;
    }

    // Method to calculate area
    public double getArea() {
        return length * width;
    }
}