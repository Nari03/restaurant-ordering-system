package soft2412_a1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {
    @Test
    public void testUserConstructor(){
        User u = new User(1, 1);
        assertEquals(1, u.getUserID());
        assertEquals(1, u.getOrder().getOrderNum());
    }
    @Test
    public void testDeleteItemFromOrder() {
        User u = new User(2, 2);
        Order order = u.getOrder();

        // Create some sample items
        Item item1 = new Item("Item1", 10.0F, Category.MAIN_COURSE, "Item 1 is the first item");
        Item item2 = new Item("Item2", 15.0F, Category.DESSERT, "Item 2 is the second item, of type dessert");

        // Add items to the order
        order.addItem(item1, 2); // Add two of item1
        order.addItem(item2, 1);

        // Ensure both items are initially in the order
        assertEquals(2, order.getItems().size());

        // Delete one item and check if it's removed
        u.delete_from_order(item1);
        assertEquals(1, order.getItems().size());
        assertNull(order.getItems().get(item1));
        assertNotNull(order.getItems().get(item2));
    }

    @Test
    public void testAddItemToOrder() {
        User u = new User(3, 3);
        Order order = u.getOrder();
        Item item = new Item("Item1", 10.0F, Category.JUICE, "This item is a juice");
        assertNull(order.getItems().get(item));
        order.addItem(item, 3); // Add three of item1
        assertNotNull(order.getItems().get(item));
        assertEquals(3, order.getItems().get(item).intValue());
    }


    @Test
    public void testDeleteFromOrder() {
        // Create a User and add items to the associated Order
        User u = new User(7, 7);
        Order order = u.getOrder();

        Item item1 = new Item("Item1", 10.0F, Category.JUICE, "juice");
        Item item2 = new Item("Item2", 15.0F, Category.DESSERT, "dessert");

        order.addItem(item1, 3); // Add three of item1
        order.addItem(item2, 2); // Add two of item2

        // Verify that the items are initially in the Order
        assertNotNull(order.getItems().get(item1));
        assertNotNull(order.getItems().get(item2));

        u.delete_from_order(item1);

        assertNull(order.getItems().get(item1));
        assertNotNull(order.getItems().get(item2));
        assertEquals(2, order.getItems().get(item2).intValue());
    }
}
