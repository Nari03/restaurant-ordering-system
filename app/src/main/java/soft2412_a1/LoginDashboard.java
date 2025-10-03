package soft2412_a1;

import java.util.*;
import java.io.*;
import java.sql.*;
import java.util.Map;

public class LoginDashboard {

    private HashMap<String, ArrayList<String>> credentials = new HashMap<>();

    public LoginDashboard(){
        getCredentials();
    }

    public UserDisplay startLogin(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello and welcome to the menu ordering system, would you like to login as a guest? (y/n)");
        String guest = null;
        if (sc.hasNext()) {
            guest = sc.nextLine().trim().toLowerCase();
        }
        else {
            return null;
        }

        if (guest.equals("y")){
            // connect to general user display but without username and password??
            return new UserDisplay();
        }
        else {
            System.out.println(" please enter your login credentials to continue:");
            String valid = null;
            while (valid==null) {

                System.out.printf("Username: ");
                String username = sc.nextLine().trim();
                System.out.printf("Password: ");
                String password = sc.nextLine().trim();


                valid = this.checkCredentials(username, password);
                if (valid==null){
                    System.out.println("Incorrect username or password entered, please try again.");
                }
                else if (valid.equals("general user")){
                    // connect to user dashboard with
                    return new UserDisplay();
                }
                else if (valid.equals("admin")){
                    // connect to admin dashboard
                    InsertRecords insert = new InsertRecords();
                    UpdateRecords update = new UpdateRecords();
                    DeleteRecords delete = new DeleteRecords();
                    return new AdminDisplay(insert, update, delete);
                }

            }
        }
        return new UserDisplay();
    }

    public String checkCredentials(String username, String password){

        for (Map.Entry<String, ArrayList<String>> entry : this.credentials.entrySet()){
            String creds_username = entry.getKey();
            ArrayList<String> value = entry.getValue();
            String creds_password = value.get(0);
            String creds_role = value.get(1);

            if (username.equals(creds_username) && password.equals(creds_password)){
                return creds_role;
            }
        }
        return null;
    }

    public HashMap<String, ArrayList<String>> getCredentials(){
        Connection conn = null;
        String sql = "SELECT * FROM Credentials";

        try {
            conn = DBConnect.getConnection();

            PreparedStatement pstatement = conn.prepareStatement(sql);


            ResultSet resultSet = pstatement.executeQuery();
            String creds_username;
            String creds_password;
            String creds_role;
            while (resultSet.next()) {
                creds_username = resultSet.getString("username");
                creds_password = resultSet.getString("password");
                creds_role = resultSet.getString("role");


                ArrayList<String> password_role = new ArrayList<>();
                password_role.add(creds_password);
                password_role.add(creds_role);

                this.credentials.put(creds_username,password_role);
            }

        } catch(SQLException e){
            System.out.println(e.getMessage());
        }finally{
            try {
                if (conn != null) {
                    conn.close();
                }
            }catch(SQLException e){
                e.printStackTrace();
            }
        }

        return this.credentials;
    }



}
