package soft2412_a1;
import java.util.ArrayList;
import java.util.List;


public class App {

    public static void start(CreateTables tables, PopulateTables populate, LoginDashboard ld, List<Item> itemList,
                             Menu menu, UpdateRecords update, OrderHistory oh, User user1) {
        // Creating all the required tables::
        tables.createCredsTable();
        tables.createItemsTable();
        tables.createOHTable();
        tables.createItListTable();


        // Entering content into the creds table::
        populate.PopulateCredentials();

        UserDisplay userDisplay = ld.startLogin();
        // Determines if user or admin

        InsertRecords insert = new InsertRecords();
        for(Item it: itemList){
            insert.insertItems(it);
        }

//        update.addToItemsList(1,"Pasta", 1);

        userDisplay.runDisplay(menu, user1, oh);



    }

    public static void startCall() {
        CreateTables tables = new CreateTables();
        PopulateTables populate = new PopulateTables();
        LoginDashboard ld = new LoginDashboard();
        List<Item> itemList = new ArrayList<Item>() {
            {
                add(new Item("Garlic Bread",(float) 3.25, Category.APPETIZER, "Toasted bread with garlic and herbs"));
                add(new Item("Caesar Salad",(float) 8.99, Category.SALAD, "Romaine lettuce, croutons, parmesan cheese, and Caesar dressing"));
                add(new Item("Chicken Alfredo Pasta",(float) 15.95, Category.MAIN_COURSE, "Creamy alfredo sauce with grilled chicken and pasta"));
                add(new Item("Grilled Salmon",(float) 18.75, Category.MAIN_COURSE, "Freshly grilled salmon fillet with lemon butter sauce"));
                add(new Item("Vegetable Stir-Fry",(float) 12.50, Category.MAIN_COURSE, "Assorted vegetables stir-fried in a savory sauce"));
                add(new Item("Tiramisu",(float) 7.99, Category.DESSERT, "Classic Italian dessert with coffee-soaked ladyfingers"));
                add(new Item("Chocolate Brownie",(float)6.50, Category.DESSERT, "Gooey, chocolaty perfection in every bite"));
                add(new Item("Mango Tango Smoothie",(float) 4.75, Category.BEVERAGE, "Refreshing blend of mango and tropical flavors"));
                add(new Item("Orange Juice",(float) 5.99, Category.BEVERAGE, "Freshly pressed Orange juice with citrus freshness"));
                add(new Item("Iced Caramel Latte",(float) 5.25, Category.BEVERAGE, "Chilled espresso with caramel syrup and milk"));
            }
        };
        Menu menu = new Menu(itemList);
        UpdateRecords update = new UpdateRecords();
        OrderHistory oh = new OrderHistory();
        User user1 = new User(1, 1);

        start(tables, populate, ld, itemList, menu, update, oh, user1);
    }
    public static void main(String[] args) {

        startCall();

        SelectMenu selectOH = new SelectMenu();
        selectOH.orderCompleted("username", 2);

    }
}

