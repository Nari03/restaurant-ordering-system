package soft2412_a1;

public class GeneralUser extends User{
    private String name;
    private String contact;
    private String username;
    private String password;

    public GeneralUser(int UserID, int orderNum, String name, String contact, String username, String password){
        super(UserID, orderNum);
        this.name = name;
        this.contact = contact;
        this.username = username;
        this.password = password;
    }

    public void insertIntoCredsTable(){
        InsertRecords insert = new InsertRecords();
        insert.insertCreds(this.username, this.password, "general user");
    }

    public String getName() {
        return this.name;
    }

    public String getContact() {
        return this.contact;
    }

    public String getUsername() {
        return this.username;
    }

    public String getPassword() {
        return this.password;
    }


}