package soft2412_a1;//package soft2412_a1;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class UserDisplayTest {

    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final ByteArrayInputStream inputStream = new ByteArrayInputStream("y\n1\n2\nq\n".getBytes());
    private UserDisplay userDisplay;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outputStream));
        System.setIn(inputStream);
        userDisplay = new UserDisplay();
    }
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();

    @BeforeEach
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    public void restoreStreams() {
        System.setOut(System.out);
    }

    private void provideInput(String data) {
        InputStream stdin = System.in;
        System.setIn(new ByteArrayInputStream(data.getBytes()));
    }


    @Test
    public void testAskChoices() {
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

        String simulatedInput = "y\ngarlic bread\n5\nn\n";

        InputStream inputStream = new ByteArrayInputStream(simulatedInput.getBytes());
        System.setIn(inputStream);


        User user = new User(1, 1);
        userDisplay.askChoices(menu, user);
        String output = outputStream.toString();
        System.out.println(output);

        assertTrue(output.contains("Would you like to add an item to your order? (y/n): "));
        assertTrue(output.contains("Which item would you like to add to your order?: "));
        assertTrue(output.contains("Enter quantity: "));
        assertTrue(output.contains("Item added to order!"));

    }



    @Test
    public void testAskChoices_AddItems() {

        String input = "y\nGrilled Salmon\n5\ny\nTiramisu\n6\nn";
        InputStream originalIn = System.in;
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        ByteArrayOutputStream outputByte = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputByte));

        UserDisplay userDisplay = new UserDisplay();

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
        Menu m = new Menu(itemList);

        User u = new User(1, 1);
        userDisplay.askChoices(m, u);

        String output = outputByte.toString();

        assertTrue(output.contains("Would you like to add an item to your order? (y/n): "));

        assertTrue(output.contains("Which item would you like to add to your order?: "));

        assertTrue(output.contains("Enter quantity: "));

        assertTrue(output.contains("Item added to order!"));
        assertTrue(output.contains("Would you like to add an item to your order? (y/n): "));
        assertTrue(output.contains("nothing more to add"));

    }

    @Test
    public void testAskChoices_AddIncorrectItems() {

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

        String simulatedInput = "y\nGarlic\nw\nn";

        InputStream inputStream = new ByteArrayInputStream(simulatedInput.getBytes());
        System.setIn(inputStream);


        User user = new User(1, 1);
        userDisplay.askChoices(menu, user);
        String output = outputStream.toString();
        System.out.println(output);

        assertTrue(output.contains("Would you like to add an item to your order? (y/n): "));
        assertTrue(output.contains("Which item would you like to add to your order?: "));
        assertTrue(output.contains("Invalid item."));
        assertTrue(output.contains("Please answer y or n."));
    }

    @Test
    public void testAskUserOptions() {
        Menu menu = new Menu();
        User user = new User(1, 2);
        OrderHistory oh = new OrderHistory();
        userDisplay.askUserOptions(menu, user, oh);
        String output = outputStream.toString();
        assertTrue(output.contains("1. View the menu + add items to your order"));
        assertTrue(output.contains("2. View the order history"));
    }

    @Test
    public void testDisplayOrder() {
        User user = new User(1, 4);
        Item item1 = new Item("Biriyani", 33.5f, Category.MAIN_COURSE, "Aromatic rice, spices, and your choice of protein");
        Item item2 = new Item("Pizza", 15.0f, Category.MAIN_COURSE, "Cheesy goodness");
        user.getOrder().addItem(item1, 2);
        user.getOrder().addItem(item2, 1);
        userDisplay.displayOrder(user);
        String output = outputStream.toString();
        assertTrue(output.contains("Biriyani : 2"));
        assertTrue(output.contains("Pizza : 1"));
    }

    @Test
    public void testCheckChanges() {
        User user = new User(1, 5);
        Item item = new Item("Biriyani", 33.5f, Category.MAIN_COURSE, "Aromatic rice, spices, and your choice of protein");
        user.getOrder().addItem(item, 2);
        userDisplay.checkChanges(user);
        String output = outputStream.toString();
        assertTrue(output.contains("do you want to edit your order? (y/n)"));
        assertTrue(output.contains("Which item do you want to make changes to?"));
    }

        @Test
        void testAddItemToOrder() {
            // Create a menu with some items
            Menu menu = new Menu();
            menu.addItem(new Item("Burger", 9.99f,Category.MAIN_COURSE, "Delicious burger"));
            menu.addItem(new Item("Fries", 2.49f,Category.APPETIZER,  "Crispy fries"));

            User user = new User(3,5);

            UserDisplay userDisplay = new UserDisplay();

            userDisplay.addItemToOrder(menu.getMenuItems().get(0), user, 2);

            assertEquals(2, user.getOrder().getItems().get(menu.getMenuItems().get(0)));

            userDisplay.addItemToOrder(menu.getMenuItems().get(1), user, 1);

            assertEquals(1, user.getOrder().getItems().get(menu.getMenuItems().get(1)));
        }

        @Test
        void testSearchForItemByName() {
            // Create a menu with some items
            Menu menu = new Menu();
            menu.addItem(new Item("Burger",  9.99f, Category.MAIN_COURSE,"Delicious burger"));
            menu.addItem(new Item("Fries", 2.49f,Category.APPETIZER,  "Crispy fries"));

            UserDisplay userDisplay = new UserDisplay();

            Item foundItem = userDisplay.searchForItem(menu, "Burger");

            assertNotNull(foundItem);
            assertEquals("Burger", foundItem.getName());
        }

        @Test
        void testSearchForItemByNumber() {
            Menu menu = new Menu();
            menu.addItem(new Item("Burger", 9.99f,Category.MAIN_COURSE,  "Delicious burger"));
            menu.addItem(new Item("Fries",  2.49f, Category.APPETIZER,"Crispy fries"));

            UserDisplay userDisplay = new UserDisplay();
            Item foundItem = userDisplay.searchForItem(menu, 2);
            assertNotNull(foundItem);
            assertEquals("Fries", foundItem.getName());
        }

        @Test
        void testDisplayMenu()
        {
            Menu menu = new Menu();
            menu.addItem(new Item("Burger", 9.99f,Category.MAIN_COURSE,  "Delicious burger"));
            menu.addItem(new Item("Fries",  2.49f, Category.APPETIZER,"Crispy fries"));

            User user = new User(1, 1);
            userDisplay.displayMenu(menu);
            String output = outputStream.toString();
            assertTrue(output.contains("----------------"));
            assertTrue(output.contains("      MENU      "));
            assertTrue(output.contains("1. Burger (MAIN_COURSE): 9.99"));
            assertTrue(output.contains("Description: Delicious burger"));


        }

    @Test
    void testCheckChanges2() {
        // Create a user with an order
        User user = new User(1, 1);
        user.getOrder().addItem(new Item("Burger", 9.99f,Category.MAIN_COURSE,  "Delicious burger"), 2);

        // Simulate user input for testing
        String simulatedInput = "y\nBurger\nd\n";
        InputStream inputStream = new ByteArrayInputStream(simulatedInput.getBytes());
        System.setIn(inputStream);

        UserDisplay userDisplay = new UserDisplay();
        userDisplay.checkChanges(user);

        // Check if the item was deleted from the order
        assertNull(user.getOrder().getItems().get("Burger"));

        // Check if the expected output is displayed
        String output = outputStream.toString();
        assertTrue(output.contains("do you want to edit your order? (y/n)"));
        assertTrue(output.contains("Which item do you want to make changes to?"));
        assertTrue(output.contains("Press d for delete or q if you want to change the quantity"));
        assertTrue(output.contains("Item edited!"));
    }

    @Test
    void testCheckChanges_EditQuantity() {
        User user = new User(1, 1);
        Item item = new Item("Burger", 9.99f,Category.MAIN_COURSE,  "Delicious burger");
        user.getOrder().addItem(item, 2);

        String simulatedInput = "y\nBurger\nq\n5\n";
        InputStream inputStream = new ByteArrayInputStream(simulatedInput.getBytes());
        System.setIn(inputStream);

        UserDisplay userDisplay = new UserDisplay();
        userDisplay.checkChanges(user);

        assertEquals(5, user.getOrder().getItems().get(item));

        String output = outputStream.toString();
        assertTrue(output.contains("do you want to edit your order? (y/n)"));
        assertTrue(output.contains("Which item do you want to make changes to?"));
        assertTrue(output.contains("Press d for delete or q if you want to change the quantity"));
        assertTrue(output.contains("What would you like the new quantity to be?"));
        assertTrue(output.contains("Item edited!"));
    }

    }


