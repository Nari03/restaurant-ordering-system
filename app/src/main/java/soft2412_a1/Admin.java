package soft2412_a1;

public class Admin {

    private String name;
    private String contact;
    private String username;
    private String password;
    InsertRecords insert;
    UpdateRecords update;
    DeleteRecords delete;

    //The setter below is for testing
    public void setInsertRecords(InsertRecords insert){
        this.insert = insert;
    }
    public void setUpdateRecords(UpdateRecords update){
        this.update = update;
    }
    public void setDeleteRecords(DeleteRecords delete){
        this.delete = delete;
    }
    public String getName(){
        return this.name;
    }
    public String getContact(){
        return this.contact;
    }
    public String getUsername(){

        return this.username;

    }
    public String getPassword(){
        return this.password;
    }
    public void setContact(String contact){
        this.contact = contact;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setPassword(String password){
        this.password = password;
    }
    public void setUsername(String username){
        this.username = username;
    }
    public void addNewMenuItems(Item item){
        insert.insertItems(item);
    }
    public void updateItemsName(String updatedName, String currentName){
        try{
            update.UpdateItemsName(updatedName, currentName);
        }catch(Exception e){
            System.out.println("error");
        }
    }
    public void updateItemsPrice(float price, String name){
        update.UpdateItemsPrice(price, name);
    }
    public void updateItemsDesc(String desc, String name){
        update.UpdateItemsDesc(desc, name);
    }
    public void removeItems(Item item){
        delete.deleteItems(item);
    }
}
