package soft2412_a1;

public class GeneralUser_2 extends User {
    private String name;
    private String contact;
    private String username;
    private String password;

    public GeneralUser_2(int userID, int orderNum, String name, String contact, String username, String password){
        super(userID, orderNum);
        this.name = name;
        this.contact = contact;
        this.username = username;
        this.password = password;
    }

    public void insertIntoCredsTable(){
        InsertRecords insert = new InsertRecords();
        insert.insertCreds(this.username, this.password, "general user");
    }

    public String getUserName() {
        return this.username;
    }

}