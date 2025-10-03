package soft2412_a1;
import java.util.*;

public interface Display {
    void askChoices(Menu menu, User user);
    void runDisplay(Menu menu, User user, OrderHistory oh);
    void displayMenu(Menu menu);
    Item searchForItem(Menu menu, String itemName);
    void addItemToOrder(Item item, User user, int quantity);
    void displayOrder(User user);
    void quit();

}
