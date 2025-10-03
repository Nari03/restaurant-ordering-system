package soft2412_a1;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import static org.mockito.Mockito.*;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.io.ByteArrayOutputStream;



public class AdminDisplayTest {

    private AdminDisplay adminDisplay;
    private Menu mockMenu;
    private User mockUser;
    private OrderHistory mockOrderHistory;

    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final ByteArrayInputStream inputStream = new ByteArrayInputStream("y\n1\n2\nq\n".getBytes());

    private void provideInput(String data) {
        ByteArrayInputStream inputStream = new ByteArrayInputStream(data.getBytes());
        System.setIn(inputStream);
    }


    @BeforeEach
    public void setUp() {
        InsertRecords insert = new InsertRecords();
        UpdateRecords update = new UpdateRecords();
        DeleteRecords delete = new DeleteRecords();
        adminDisplay = new AdminDisplay(insert,update,delete);
        mockMenu = mock(Menu.class);
        mockUser = mock(User.class);
        mockOrderHistory = mock(OrderHistory.class);
        System.setOut(new PrintStream(outputStream));
        System.setIn(inputStream);
    }

    @BeforeEach
    public void setUpStreams() {
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    public void restoreStreams() {
        System.setOut(System.out);
        System.setIn(System.in);
    }

    @Test
    void testAskAdminOptions_InvalidInput() {
        // Test for invalid input
        Menu mockMenu = mock(Menu.class);
        User mockUser = mock(User.class);
        OrderHistory mockOrderHistory = mock(OrderHistory.class);

        // Redirecting System.out
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        provideInput("invalid");

        adminDisplay.askAdminOptions(mockMenu, mockUser, mockOrderHistory);

        // Capturing the output
        String output = outputStream.toString().trim();

        assertTrue(output.contains("Please enter a valid input."));
    }

    @Test
    public void testRemoveFromMenu() {
        // Redirect System.in for testing user input
        provideInput("TestItem\n");

        // Mocking admin.removeItems(item) to check if it's called
        Admin mockAdmin = mock(Admin.class);
        doNothing().when(mockAdmin).removeItems(any(Item.class));

        // Creating a sample menu with a TestItem
        Menu testMenu = new Menu();
        testMenu.addItem(new Item("TestItem", 10.0f, Category.ITALIAN, "TestDescription"));

        adminDisplay.setAdmin(mockAdmin);
        adminDisplay.removeFromMenu(testMenu);

        verify(mockAdmin, times(1)).removeItems(argThat(item -> item.getName().equals("TestItem")));

        // Verify output
        String output = outputStream.toString().trim();
        assertTrue(output.contains("Item TestItem removed successfully."));
    }

    @Test
    public void testUpdateMenu_name() {
        // Redirect System.in for testing user input
        provideInput("TestItem\n1\nNewTestItem\n");

        // Mocking admin.updateItemsName(newName, itemName) to check if it's called
        Admin mockAdmin = mock(Admin.class);
        doNothing().when(mockAdmin).updateItemsName(anyString(), anyString());

        // Creating a sample menu with a TestItem
        Menu testMenu = new Menu();
        testMenu.addItem(new Item("TestItem", 10.0f, Category.ITALIAN, "TestDescription"));

        adminDisplay.setAdmin(mockAdmin);
        adminDisplay.updateMenu(testMenu);

        verify(mockAdmin, times(1)).updateItemsName(eq("NewTestItem"), eq("TestItem"));
    }
    @Test
    public void testUpdateMenu_price() {
        provideInput("TestItem\n3\n15.0\n");

        Admin mockAdmin = mock(Admin.class);
        doNothing().when(mockAdmin).updateItemsPrice(anyFloat(), anyString());

        Menu testMenu = new Menu();
        testMenu.addItem(new Item("TestItem", 10.0f, Category.ITALIAN, "TestDescription"));

        adminDisplay.setAdmin(mockAdmin);
        adminDisplay.updateMenu(testMenu);

        verify(mockAdmin, times(1)).updateItemsPrice(eq(15.0f), eq("TestItem"));
    }

    @Test
    public void testUpdateMenu_desc() {
        provideInput("TestItem\n2\nTestDescriptionUpdated\n");

        Admin mockAdmin = mock(Admin.class);
        doNothing().when(mockAdmin).updateItemsDesc(anyString(), anyString());

        Menu testMenu = new Menu();
        testMenu.addItem(new Item("TestItem", 10.0f, Category.ITALIAN, "TestDescription"));

        adminDisplay.setAdmin(mockAdmin);
        adminDisplay.updateMenu(testMenu);

        verify(mockAdmin, times(1)).updateItemsDesc(eq("TestDescriptionUpdated"), eq("TestItem"));
    }


    @Test
    public void testAddToMenu() {
        provideInput("TestItem\nITALIAN\nTestDescription\n10.0\n");

        Admin mockAdmin = mock(Admin.class);
        doNothing().when(mockAdmin).addNewMenuItems(any(Item.class));

        Item testItem = new Item("TestItem", 10.0f, Category.ITALIAN, "TestDescription");

        adminDisplay.setAdmin(mockAdmin);
        adminDisplay.addtoMenu();

        verify(mockAdmin, times(1)).addNewMenuItems(argThat(item -> item.getName().equals("TestItem")
                                                                && item.getPrice() == 10.0f
                                                                && item.getCategory() == Category.ITALIAN
                                                                && item.getDescription().equals("TestDescription")));

    }

    @Test
    public void testAddToMenu2()
    {
        String simulatedInput = " Chicken Tikka Masala\nMasala\nMAIN_COURSE\nYummy chicken\nf\n0\n14.99\n";
        InputStream inputStream = new ByteArrayInputStream(simulatedInput.getBytes());
        System.setIn(inputStream);

        adminDisplay.addtoMenu();
        String output = outputStream.toString();
        System.out.println(output);


        assertTrue(output.contains("Sure! What is the name of this new item?"));
        assertTrue(output.contains("Enter the category for "));
        assertTrue(output.contains("Enter a valid category (case sensitive). Our categories include:"));
        assertTrue(output.contains("Enter the price for "));
        assertTrue(output.contains("Please enter a valid numeric input."));

    }

    @Test
    public void testRemoveFromMenuInvalid()
    {
        String simulatedInput = "juice\nBiriyani\n";
        InputStream inputStream = new ByteArrayInputStream(simulatedInput.getBytes());
        System.setIn(inputStream);

        Menu menu = new Menu();
        Item item1 = new Item("Biriyani", 33.5f, Category.MAIN_COURSE, "Aromatic rice, spices, and your choice of protein");
        Item item2 = new Item("Pizza", 15.0f, Category.MAIN_COURSE, "Cheesy goodness");
        menu.addItem(item1);
        menu.addItem(item2);
        adminDisplay.removeFromMenu(menu);
        String output = outputStream.toString();
        System.out.println(output);


        assertTrue(output.contains("Sure thing. What is the name of the Item you would like to update?"));
        assertTrue(output.contains("Please enter the name of an existing item (case sensitive):"));
    }

    @Test void updateMenuInvlaid()
    {
        String simulatedInput = "juice\nBiriyani\n1\n";
        InputStream inputStream = new ByteArrayInputStream(simulatedInput.getBytes());
        System.setIn(inputStream);

        Menu menu = new Menu();
        Item item1 = new Item("Biriyani", 33.5f, Category.MAIN_COURSE, "Aromatic rice, spices, and your choice of protein");
        Item item2 = new Item("Pizza", 15.0f, Category.MAIN_COURSE, "Cheesy goodness");
        menu.addItem(item1);
        menu.addItem(item2);
        adminDisplay.removeFromMenu(menu);
        String output = outputStream.toString();
        System.out.println(output);


        assertTrue(output.contains("Sure thing. What is the name of the Item you would like to update?"));
        assertTrue(output.contains("Please enter the name of an existing item (case sensitive):"));

    }


}

