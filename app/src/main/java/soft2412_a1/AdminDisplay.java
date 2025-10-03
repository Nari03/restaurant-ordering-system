package soft2412_a1;
import java.util.*;

class AdminDisplay extends UserDisplay implements Display{

    private Admin admin = new Admin();

    InsertRecords insert;
    UpdateRecords update;
    DeleteRecords delete;

    public AdminDisplay(InsertRecords insert, UpdateRecords update, DeleteRecords delete){
        this.insert = insert;
        this.update = update;
        this.delete = delete;
        admin.setInsertRecords(insert);
        admin.setUpdateRecords(update);
        admin.setDeleteRecords(delete);
    }
    public void setAdmin(Admin admin){
        this.admin = admin;
    }

    @Override
    public void runDisplay(Menu menu, User user, OrderHistory oh) {
        System.out.println("Hello Admin!");
        while (true) {
            this.askAdminOptions(menu, user, oh);
        }
    }

    @Override
    public void endOrderMessage() {
        SelectMenu selectOH = new SelectMenu();
        InsertRecords ir = new InsertRecords();
        int currentOrderID = ir.countOH();
        selectOH.orderCompleted(admin.getUsername(), currentOrderID);
    }

    public void askAdminOptions(Menu menu, User user, OrderHistory oh){

        Scanner scanner = new Scanner(System.in);
            this.userOptionsDisplay();
            System.out.println("3. Add new menu items");
            System.out.println("4. Update existing items");
            System.out.println("5. Remove outdated items from the menu");
            System.out.println("What would you like to do? (enter q to quit the program): ");

            String input = scanner.nextLine();

            if (input.equals("1")) {
                SelectMenu select = new SelectMenu();
                select.selectAllItems();
                this.askChoices(menu, user);
            }else if (input.equals("2")){
                oh.displayOH();
            }else if (input.equals("3")){
                addtoMenu();
            }else if (input.equals("4")){
                updateMenu(menu);
            }else if (input.equals("5")) {
                removeFromMenu(menu);
            }else if (input.equals("q")){
                quit();
            }else{
                System.out.println("Please enter a valid input.");
            }

    }

    public void addtoMenu(){

        Scanner scanner = new Scanner(System.in);
        System.out.println("Sure! What is the name of this new item?");
        String name = scanner.nextLine();

        System.out.println("Enter the category for " + name + ": ");
        Category category = null;

        while (category == null) {
            try {
                category = Category.valueOf(scanner.nextLine());
            } catch (IllegalArgumentException e) {
                System.out.println("Enter a valid category (case sensitive). Our categories include:");
                for (Category cat : Category.values()) {
                    System.out.print(" " + cat + " ");
                }
                System.out.println();
            }
        }

        System.out.println("Enter the description for " + name + ": ");
        String description = scanner.nextLine();

        float price = 0;
        while (price == 0) {
            try {
                System.out.println("Enter the price for " + name + ": ");
                String priceString = scanner.nextLine();
                price = Float.parseFloat(priceString);

                if (price == 0) {
                    System.out.println("Please enter a non-zero value.");
                    continue;
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid numeric input.");
            }
        }

        Item item = new Item(name, price, category, description);
        admin.addNewMenuItems(item);

        System.out.println("Item "+ name +" added successfully.");
        System.out.println("Here is the updated Items table: ");
        SelectMenu select = new SelectMenu();
        select.selectAllItems();

    }
    public void updateMenu(Menu menu){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Sure thing. What is the name of the Item you would like to update?");
        String itemName = null;
        Item item = null;

        while(item == null){
            itemName = scanner.nextLine();
            try{
                item = new Item(searchForItem(menu, itemName));
            }catch(Exception e){
                System.out.println("Please enter the name of an existing item (case sensitive): ");
                continue;
            }
        }

        System.out.println("Would you like to: ");
        System.out.println("1. Update the name of this item");
        System.out.println("2. Update the description of this item");
        System.out.println("3. Update the price of this item");

        String updateInput = scanner.nextLine();

        if(updateInput.equals("1")){

            System.out.println("Enter a new name for "+ itemName + ": ");
            String newName = scanner.nextLine();
            admin.updateItemsName(newName, itemName);

            System.out.println("Updated item "+ newName + " successfully.");
            System.out.println("Here is the updated Items table: ");
            SelectMenu select = new SelectMenu();
            select.selectAllItems();

        }else if(updateInput.equals("2")){

            System.out.println("Enter a new description for "+ itemName + ": ");
            String newDesc = scanner.nextLine();
            admin.updateItemsDesc(newDesc, itemName);
            System.out.println("Updated the description of "+ itemName + " successfully.");

        }else if(updateInput.equals("3")){

        System.out.println("Enter a new price for "+ itemName + ": ");
        String newPrice = null;

        while(newPrice == null){
            newPrice = scanner.nextLine();
            try{
                float update = Float.parseFloat(newPrice);

                admin.updateItemsPrice(update, itemName);
            }catch(Exception e){
                System.out.println("Please enter a number. Try again: ");
                newPrice = null;
                continue;
            }
        }

        System.out.println("Updated item "+ itemName + "'s price successfully.");
        System.out.println("Here is the updated Items table: ");
        SelectMenu select = new SelectMenu();
        select.selectAllItems();

        }
    }

    public void removeFromMenu(Menu menu){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Sure thing. What is the name of the Item you would like to update?");
        String itemName = scanner.nextLine();

        Item item = null;
        while(item == null){
            try{
                item = new Item(searchForItem(menu, itemName));
                admin.removeItems(item);
            }catch(Exception e){
                System.out.println("Please enter the name of an existing item (case sensitive): ");
                itemName = scanner.nextLine();
                continue;
            }
        }

        System.out.println("Item " + itemName + " removed successfully.");
        System.out.println("Here is the updated Items table: ");
        SelectMenu select = new SelectMenu();
        select.selectAllItems();
    }

}