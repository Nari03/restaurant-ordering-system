package soft2412_a1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ItemTest
{
    @Test
    public void testItemConstructor()
    {
        String name = "Biriyani";
        Item item = new Item("Biriyani", 33.5f, Category.MAIN_COURSE, "Aromatic rice, spices, and your choice of protein");
        assertEquals("Biriyani",item.getName());
        assertEquals(Category.MAIN_COURSE, item.getCategory());
        assertEquals("Aromatic rice, spices, and your choice of protein", item.getDescription());
        assertEquals(33.5f, item.getPrice());
    }

    @Test
    public void testItemSettersAndGetters() {
        Item item = new Item("Pizza", 12.99f, Category.APPETIZER, "Delicious cheesy pizza.");

        item.setName("Margherita Pizza");
        assertEquals("Margherita Pizza", item.getName());
        item.setPrice(15.99f);
        assertEquals(15.99f, item.getPrice());
        item.setCategory(Category.MAIN_COURSE);
        assertEquals(Category.MAIN_COURSE, item.getCategory());
        item.setDescription("Fresh tomatoes, mozzarella, and basil.");
        assertEquals("Fresh tomatoes, mozzarella, and basil.", item.getDescription());
    }

    @Test
    public void testItemCopyConstructor() {
        Item originalItem = new Item("Sushi", 22.5f, Category.APPETIZER, "Assorted sushi rolls.");
        Item copiedItem = new Item(originalItem);

        // Check that the copied item has the same attributes as the original item
        assertEquals(originalItem.getName(), copiedItem.getName());
        assertEquals(originalItem.getCategory(), copiedItem.getCategory());
        assertEquals(originalItem.getDescription(), copiedItem.getDescription());
        assertEquals(originalItem.getPrice(), copiedItem.getPrice());
    }


}

