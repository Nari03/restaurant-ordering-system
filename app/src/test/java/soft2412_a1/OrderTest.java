package soft2412_a1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.HashMap;
import java.util.Map;

public class OrderTest {
    @Test
    public void testOrderConstructorAndGetOrderNum() {
        int orderNum = 123;
        Order order = new Order(orderNum);
        assertEquals(orderNum, order.getOrderNum());
    }
    @Test
    public void testAddItemAndDeleteItem() {
        Order order = new Order(456);
        Item item1 = new Item("Pizza", 12.99f, Category.MAIN_COURSE, "Delicious pizza.");
        Item item2 = new Item("Burger", 8.99f, Category.MAIN_COURSE, "Juicy beef patty.");
        order.addItem(item1, 2);
        assertEquals(2, order.getItems().get(item1).intValue());
        order.addItem(item2, 3);
        assertEquals(3, order.getItems().get(item2).intValue());
        order.deleteItem(item1);
        assertNull(order.getItems().get(item1));
        order.deleteItem(item1);
        assertNull(order.getItems().get(item1));
        order.deleteItem(item2);
        assertNull(order.getItems().get(item2));
    }

    @Test
    public void testSetOrder() {
        Order order = new Order(789);
        Item item1 = new Item("Salad", 6.99f, Category.APPETIZER, "Fresh garden salad.");
        Item item2 = new Item("Pasta", 10.99f, Category.MAIN_COURSE, "Homemade pasta.");
        Map<Item, Integer> itemsMap = new HashMap<>();
        itemsMap.put(item1, 1);
        itemsMap.put(item2, 2);
        order.setOrder(itemsMap);

        assertEquals(1, order.getItems().get(item1).intValue());
        assertEquals(2, order.getItems().get(item2).intValue());
    }
    @Test
    public void testGetTotalWithNoItems() {
        Order order = new Order(1);

        // Verify that the total is initially 0 when no items are added
        assertEquals(0.00, order.getTotal(), 0.001);
    }

    @Test
    public void testGetTotalWithOneItem() {
        Order order = new Order(2);

        // Create a sample item with a price of $10.00
        Item item1 = new Item("Item1", 10.00F, Category.DESSERT, "dessert");
        order.addItem(item1, 2); // Add two of item1

        // Verify that the total is calculated correctly (2 * $10.00 = $20.00)
        assertEquals(20.00, order.getTotal(), 0.001);
    }

}
