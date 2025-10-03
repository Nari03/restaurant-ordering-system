package soft2412_a1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class OrderHistory {
    private InsertRecords insertRecords;

    public void setInsertRecords(InsertRecords insertRecords) {
        this.insertRecords = insertRecords;
    }

    public void displayOH() {
        System.out.println("-------------------------");
        System.out.println("      ORDER HISTORY      ");
        System.out.println("-------------------------");
        SelectMenu sm = new SelectMenu();
        sm.selectAllOH();
        this.searchOH(sm);
    }

    public void searchOH(SelectMenu sm) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\nPlease enter the order ID to search for: ");
        int searchId;
        try {
            searchId = sc.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("That is not a number. Aborting.");
            return;
        }
        InsertRecords ir = new InsertRecords();

        if (searchId > ir.countOH()) {
            System.out.printf("Order with order ID %d does not exist.\n", searchId);
        }
        else {
            System.out.printf("Here is the order with order ID %d:\n", searchId);
            sm.selectPreviousOrderOH(searchId);
        }

    }

}
