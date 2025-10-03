package soft2412_a1;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.text.DecimalFormat;

public class Order
{
    private Map<Item, Integer> items;
    private int orderNum;

    public Order(int num)
    {
        orderNum = num;
        items = new HashMap<Item, Integer>();
    }
    public int getOrderNum() {
        return orderNum;
    }

    public Map<Item, Integer> getItems() {
        return items;
    }

    public void setOrder(Map<Item, Integer> items) {
        this.items = items;
    }

    public void addItem(Item i, int quantity)
    {
        if (items.containsKey(i)) {
            int currQuantity = items.get(i);
            items.put(i, currQuantity + quantity);
        }
        else {
            items.put(i, quantity);
        }
    }

    public void editItemQuantity(Item i, int quantity)
    {
        items.put(i, quantity);
    }

    public void deleteItem(Item i)
    {
        items.remove(i);
    }

    public double getTotal() {
        double total = 0;
        for (Map.Entry<Item, Integer> set: items.entrySet()) {
            total += (set.getKey().getPrice()) * (set.getValue());
        }
        DecimalFormat df = new DecimalFormat("0.00");
        total = Double.valueOf(df.format(total));
        return total;
    }


}


