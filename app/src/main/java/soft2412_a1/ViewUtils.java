package soft2412_a1;
import java.util.*;

class ViewUtils{

    public static int displayMenu(String header, String[] options, String prompt){
//         this prints the header and options and calls on the getInput then validates the input number
        System.out.println("\n" + "header" + "\n");

        for(int i = 0; i < options.length; i++){
            System.out.println((i+1) + ". " + options[i]);
        }
//         validating input
        int selection = getInput(prompt);

        while(true){
           if(selection < 0 || selection > options.length){
               System.out.println("Invalid input.");
               return -1;
           }else{break;}
        }

        return selection;

    }

    public static void displayMessage(String username, int id){
        //  this prints the order confirmation message for the user
        System.out.println("\n" + "Dear " + username + " (order id " + id + "), Thank You for your order." + "\n");

    }

    public static void confirmDeliveryOrPickup(){
        //  after the order has been confirmed, ask if the user want a delivery or pickup
        System.out.println("\n" + "Would you like delivery or pickup?");
        System.out.println("\n" + "You can choose:");
        System.out.println("1. Delivery");
        System.out.println("2. Pickup" + "\n");
        
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();

        if (input.equals("1") || input.equals("Delivery")) {
            System.out.println("Received request for Delivery");
        }
        else if (input.equals("2") || input.equals("Pickup")){
            System.out.println("Received request for Pickup");
        }
        else{
            System.out.println("\n" + "Invalid option received. Please enter choices 1 or 2" + "\n");
        }
    }

   public static int getInput(String prompt){
//         this prints the prompt and returns the response
//         NOTE: for the sake of simplicity, the only valid input is int, can change this later.

    Scanner scanner = new Scanner(System.in);
    int response;
    System.out.println(prompt);
    while(true){
        String input = scanner.nextLine();

        try{
            response = Integer.parseInt(input);
            return response;
            }catch(NumberFormatException e){
                System.out.println("Invalid input: Please enter a number.");
            }

        }
    }
}


