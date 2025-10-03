package soft2412_a1;

import java.util.ArrayList;
import java.util.List;

public class PopulateTables {
    List<GeneralUser> userList;

    public void PopulateCredentials() {

        this.userList = new ArrayList<GeneralUser>() {
            {
                add(new GeneralUser(101, 1, "Mohitha","222983444","mmoh","0000"));
                add(new GeneralUser(102, 2, "Niranjana","222983444","nsax","0000"));
                add(new GeneralUser(102, 1, "Kathy","222983444","kkri","0000"));
                add(new GeneralUser(102, 1, "Shreeya","222983444","sgup","0000"));
                add(new GeneralUser(102, 1, "Yasmine","222983444","yasm","0000"));
                add(new GeneralUser(103, 1, "Hunter", "222983444","yasm","0000"));
            }
        };

        for(GeneralUser u : userList){
            u.insertIntoCredsTable();
        }

    }

    public List<GeneralUser> getUserList() {
        return this.userList;
    }

}