package soft2412_a1;


import java.util.ArrayList;
import java.util.List;

public class Menu {
    private List<Item> menu;

    public Menu(List<Item> menu) {
        this.menu = menu;
        InsertRecords insert = new InsertRecords();

        for (Item item: this.menu) {
                insert.insertItems(item);

        }
    }
    public Menu()
    {
        this.menu = new ArrayList<>();
    }


    public List<Item> getMenuItems() {
        return this.menu;
    }


    public void addItem(Item item)
    {
        InsertRecords insert = new InsertRecords();
        menu.add(item);
        insert.insertItems(item);
    }

}
