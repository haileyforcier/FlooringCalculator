public class RoomFlooring {
    private RoomDimension dimension;
    private double costPerSquareFoot;

    // Constructor to initialize RoomDimension and costPerSquareFoot
    public RoomFlooring(RoomDimension dimension, double costPerSquareFoot) {
        this.dimension = dimension;
        this.costPerSquareFoot = costPerSquareFoot;
    }

    // Method to calculate total flooring cost
    public double getTotalCost() {
        return dimension.getArea() * costPerSquareFoot;
    }
}
