import java.util.Scanner;

public class FlooringCalculatorProgram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get room dimensions from user
        System.out.print("Please enter the length of the room: ");
        double length = input.nextDouble();

        System.out.print("Please enter the width of the room: ");
        double width = input.nextDouble();

        // Create RoomDimension object
        RoomDimension roomDimension = new RoomDimension(length, width);

        // Get cost per square foot of flooring from user
        System.out.print("Please enter the cost per square foot of the flooring: ");
        double costPerSquareFoot = input.nextDouble();

        // Create RoomFlooring object
        RoomFlooring roomFlooring = new RoomFlooring(roomDimension, costPerSquareFoot);

        // Display total cost
        System.out.printf("The total cost to floor the room is: $%.2f%n", roomFlooring.getTotalCost());

        input.close();
    }
}