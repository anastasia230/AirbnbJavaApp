import java.util.Scanner;

public class Main {
    String userInput ;
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);  // Create a Scanner object
        System.out.println("Would you like to create or read a file (C/R)"); // asks user for input
        String x = input.nextLine();  // Read user input
        if (x.equals("C")){

            // Asks user for room info
            System.out.println("Room Name: ");
            String roomName  = input.nextLine();

            System.out.println("Area: ");
            String area = input.nextLine();

            System.out.println("Number of people: ");
            int noOfPersons = input.nextInt();

            System.out.println("Rating: ");
            int stars = input.nextInt();

            System.out.println("Number of reviews: ");
            int noOfReviews = input.nextInt();

            Room room = new Room(roomName, noOfPersons, area ,stars, noOfReviews);// Creates Room object
            room.createFile(roomName);// Creates json file
        }
        else if(x.equals("R")){
            System.out.println("Give room name: "); // Asks user for room name (Room name)
            String name = input.nextLine();
            Room room = Room.readFile(name + ".json"); // Creates Room object from the json file
            System.out.println(room.toString()); // Prints room info
        }

        input.close(); // Close scanner
    }
    
}
