package soft2412_a1;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MenuTest {
    @Test
    public void testMenuConstructor(){
        Menu m = new Menu(new ArrayList<Item>(Arrays.asList(new Item("a", 1, Category.JUICE, "a juice"),
                new Item("b", (float) -2.0, Category.DESSERT, "very sweet"))));

        assertEquals(2, m.getMenuItems().size());

        assertEquals("a", m.getMenuItems().get(0).getName());
        assertEquals(1, m.getMenuItems().get(0).getPrice());
        assertEquals(Category.JUICE, m.getMenuItems().get(0).getCategory());
        assertEquals("a juice", m.getMenuItems().get(0).getDescription());

        assertEquals("b", m.getMenuItems().get(1).getName());
        assertEquals(-2.0, m.getMenuItems().get(1).getPrice());
        assertEquals(Category.DESSERT, m.getMenuItems().get(1).getCategory());
        assertEquals("very sweet", m.getMenuItems().get(1).getDescription());
    }

    @Test
    public void testMenuConstructorEmpty(){
        Menu m = new Menu();

        assertEquals(0, m.getMenuItems().size());
    }

    @Test
    public void testAddItem(){
        Menu m = new Menu();

        Item item = new Item("milk", 2, Category.BEVERAGE, "creamy");
        m.addItem(item);

        assertEquals(1, m.getMenuItems().size()); //check one item in menu
        assertEquals(item, m.getMenuItems().get(0)); //check it contains item

    }


}