package soft2412_a1;

public class Item{
    private String name;
    private String description;
    private Category category;
    private float price;

    public Item(String name, float price, Category category, String description){
        this.name = name;
        this.price = price;
        this.category =category;
        this.description = description;
    }
    public Item(Item item){
        this.name = item.getName();
        this.price = item.getPrice();
        this.category = item.getCategory();
        this.description = item.getDescription();
    }

    public void setDescription(String description){
        this.description = description;
    }
    public void setCategory(Category category){
            this.category = category;
    }
    public String getName()
    {
        return this.name;
    }

    public Category getCategory() {
        return category;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public float getPrice() {
        return price;
    }

}
