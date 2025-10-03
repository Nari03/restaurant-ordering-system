package soft2412_a1;
import java.util.*;

import static java.lang.Integer.parseInt;

public class UserDisplay implements Display{
    //user specific implementation

    private UserDisplay us;


    public void askChoices(Menu menu, User user) {
        Scanner sc = new Scanner(System.in);
        boolean stillAdding = true;
        while (stillAdding) {
            System.out.println("\nWould you like to add an item to your order? (y/n): ");
            String addDecision = sc.nextLine();
            if (addDecision.toLowerCase().equals("y")) {
                System.out.println("Which item would you like to add to your order?: ");

                String itemToAdd = sc.nextLine();
                Item item = this.searchForItem(menu, itemToAdd); //search  by item name

                if (item == null) {
                    System.out.println("\nInvalid item.");
                }
                else {
                    System.out.println("\nEnter quantity: ");
                    int quantity = sc.nextInt();
                    sc.nextLine(); //to consume newline char
                    this.addItemToOrder(item, user, quantity);

                    System.out.println("Item added to order!");
                }
            }
            else if (addDecision.toLowerCase().equals("n")) {
                //no, don't add
                System.out.println("nothing more to add");
                stillAdding = false;
            }
            else {
                System.out.printf("Please answer y or n. \"%s\" is not a valid response.\n", addDecision);
            }
            displayOrder(user);
        }
    }

    public void runDisplay(Menu menu, User user, OrderHistory oh) {
        System.out.println("Hello User!");
        while (true) {
            this.askUserOptions(menu, user, oh);
        }
    }

    public void userOptionsDisplay() {
        System.out.println("\nYou can:");
        System.out.println("1. View the menu + add items to your order");
        System.out.println("2. View the order history");
    }

    public void askUserOptions(Menu menu, User user, OrderHistory oh){

        Scanner scanner = new Scanner(System.in);
        this.userOptionsDisplay();
        System.out.println("What would you like to do? (enter q to quit the program): ");

        String input = scanner.nextLine();

        if (input.equals("1")) {
            InsertRecords ir = new InsertRecords();
            ir.insertOH(user.getOrder().getTotal());
            SelectMenu select = new SelectMenu();
            select.selectAllItems();
            this.askChoices(menu, user);
            this.checkChanges(user);
            UpdateRecords ur = new UpdateRecords();
            ur.UpdateOHisComplete(ir.countOH(),"yes");
            ur.UpdateOHTotal(ir.countOH(), user.getOrder().getTotal());
            this.endOrderMessage();
        }else if (input.equals("2")){
            oh.displayOH();
        }else if (input.equals("q")){
            this.quit();
        }else{
            System.out.println("Please enter a valid input.");
        }

    }

    public void endOrderMessage() {
        SelectMenu selectOH = new SelectMenu();
        InsertRecords ir = new InsertRecords();
        int currentOrderID = ir.countOH();
        selectOH.orderCompleted("user", currentOrderID);
    }

    public void displayMenu(Menu menu) {
        //print out menu options
        System.out.println("\n");
        System.out.println("----------------");
        System.out.println("      MENU      ");
        System.out.println("----------------");

        Item currentItem = null;

        for (int i = 0; i < menu.getMenuItems().size(); i++) {
            currentItem = menu.getMenuItems().get(i);
            System.out.printf("%d. %s (%s): %.2f\n", i+1, currentItem.getName(), currentItem.getCategory(),
                    currentItem.getPrice());
            System.out.printf("Description: %s\n\n", currentItem.getDescription());
        }
    }

    public Item searchForItem(Menu menu, String itemName) {
        //search through menu for item
        Item item = null;
        Item menu_item = null;
        for (int i = 0; i < menu.getMenuItems().size(); i++)
        {
            menu_item = menu.getMenuItems().get(i);
            if (menu_item.getName().toLowerCase().equals(itemName.toLowerCase())) {
                //item found
                System.out.println("Item found");
                item = menu_item;
                break;
            }
        }
        return item;
    }

    public Item searchForItem(Menu menu, int itemNum) {
        //search through menu for item
        Item item = null;
        Item menu_item = null;
        for (int i = 0; i < menu.getMenuItems().size(); i++)
        {
            menu_item = menu.getMenuItems().get(i);
            if (itemNum == i + 1) {
                //item found
                System.out.println("Item found");
                item = menu_item;
                break;
            }
        }
        return item;
    }

    public Item searchForItem(Order order, String itemName) {
        //search through menu for item
        Item item = null;
        Map<Item, Integer> items = order.getItems();

        for (Map.Entry<Item, Integer> entry : items.entrySet()) {
            if(entry.getKey().getName().equals(itemName))
            {
                item = entry.getKey();
                break;
            }
        }
        return item;
    }
    public void addItemToOrder(Item item, User user, int quantity) {
        user.getOrder().addItem(item, quantity);
        InsertRecords insertRecord = new InsertRecords();
        Scanner sc = new Scanner(System.in);

        insertRecord.insertItemsList(1, item.getName(),quantity);

    }

    public void displayOrder(User user)
        {
        //need to work on this part
        System.out.println("\nCurrent Order");
        Map<Item, Integer> order = (Map<Item, Integer>) user.getOrder().getItems();

        for (Map.Entry<Item, Integer> entry : order.entrySet()) {
            Item item = entry.getKey();
            Integer quantity = entry.getValue();

            // Now you can access the key and value
            System.out.println(item.getName() + " : " + quantity);
        }


        }
        public void checkChanges(User user)
        {
            System.out.println("do you want to edit your order? (y/n)");
            Scanner sc = new Scanner(System.in);
            String c = sc.nextLine();
            String item_str = null;
            int item_num = 0;
            if(c.equals("y") || c.equals("Y"))
            {
                System.out.println("Which item do you want to make changes to?");
                item_str = sc.nextLine();
                Item item = this.searchForItem(user.getOrder(), item_str);
                if (item == null) {
                    System.out.println("\nInvalid item.");
                }
                else {
                    System.out.println("\nPress d for delete or q if you want to change the quantity  ");
                    String choice = sc.nextLine();

                    if(choice.equals("d"))
                    {
                        user.delete_from_order(item);
                    }
                    else if(choice.equals("q"))
                    {
                        System.out.println("What would you like the new quantity to be?");
                        int quantity = sc.nextInt();
                        user.getOrder().editItemQuantity(item, quantity);
                    }
                    else
                    {
                        System.out.println("Invalid entry");
                    }
                    System.out.println("Item edited!");
                }

            }
            displayOrder(user);
            return;

        }

     public void quit() {
        System.out.println("Thank you for visiting!");
        System.exit(0);
     }
     


}
