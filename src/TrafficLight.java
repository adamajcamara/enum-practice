
import java.util.Scanner;
public enum TrafficLight {
    RED("Stop"), YELLOW("Get Ready"), GREEN("Go");

    //Private files
    private String color;


    // This is a constructor
    TrafficLight(String text) {
        color = text;
    }

    // getter method to get color
    public String getColor() {
        return color;
    }
}
 class Main {
     public static void main(String[] args) {

         //  Using Scanner method to get user input
         Scanner input = new Scanner(System.in);
         System.out.println("Enter a Traffic Light Color:");

         // Reads user input
         String userInput = input.nextLine().toUpperCase();

         // Converts String text to enum
         TrafficLight light = TrafficLight.valueOf(userInput);

         System.out.println(light.getColor());

         System.out.println("....................");

         // Looping through the colors
         for (TrafficLight t : TrafficLight.values()) {
             System.out.println(t);
         }
     }
 }
