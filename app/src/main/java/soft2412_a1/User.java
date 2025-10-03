package soft2412_a1;

public class User {
    private Integer userID;
    private Order order;
    //order should contain a list of items + maybe be responsible for adding them?

    //user info not saved, only have one order for each user at a time
    //make a "new" user for each order

    public User(int userID, int orderNum) {
        this.userID = userID; //next integer that has not been used for a user id
        this.order = new Order(orderNum);
    }



    public int getUserID() { return this.userID; }
    public Order getOrder() {
        return this.order;
    }


    public void delete_from_order(Item item)
    {
        order.deleteItem(item);
    }


}