package soft2412_a1;

import java.sql.*;
import java.util.*;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class InsertRecords{

    public void insertItems(Item item){

        String name = item.getName();
        String category = item.getCategory().toString();
        String description = item.getDescription();
        double price = item.getPrice();

        Connection conn = null;
        String sql = "INSERT OR IGNORE INTO Items(name, category, description, price) VALUES(?, ?, ?, ?)";

        try{
            //connect to the database
            conn = DBConnect.getConnection();

            //insert
            PreparedStatement pstatement = conn.prepareStatement(sql);
            pstatement.setString(1, name);
            pstatement.setString(2, category);
            pstatement.setString(3, description);
            pstatement.setDouble(4, price);
            pstatement.executeUpdate();

        }catch(SQLException e){
            System.out.println(e.getMessage());
        }finally{
            try{
                if(conn != null){
                    conn.close();
                }
            }catch(SQLException e){
                e.printStackTrace();
            }
        }
    }
    public void insertOH(double total_amount){
        int id = this.countOH() + 1;
        if (id == 0) { //this means countOH returned -1, so error
            return;
        }
        Connection conn = null;
        String sql = "INSERT OR IGNORE INTO OrderHistory(id, date, isComplete, total_amount) VALUES(?, ?, ?, ?)";

         try{
            // Get the current date and time
            LocalDateTime currentDateTime = LocalDateTime.now();

            // Convert LocalDateTime to a SQL Timestamp
            Timestamp timestamp = Timestamp.valueOf(currentDateTime);

            // Define a format for your date and time
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

            // Format the timestamp as a string
            String formattedDateTime = currentDateTime.format(formatter);

            // Connect to the database
            conn = DBConnect.getConnection();

            // Insert
            PreparedStatement pstatement = conn.prepareStatement(sql);
            pstatement.setInt(1, id);
            pstatement.setString(2, formattedDateTime); // Use formatted date time as a string
            pstatement.setString(3,"no"); // Use this method essentially to make a new cart
            pstatement.setDouble(4, total_amount);
            pstatement.executeUpdate();


         }catch(SQLException e){
             System.out.println(e.getMessage());
         }finally{
             try{
                 if(conn != null){
                     conn.close();
                 }
             }catch(SQLException e){
                 e.printStackTrace();
             }
         }
     }
    public void insertItemsList(int id, String item, int quantity){
        Connection conn = null;
        PreparedStatement selectStatement = null;
        PreparedStatement pstatement = null;

        String selectSQL = "SELECT * FROM ItemsList WHERE item = ?";
        String sql = "INSERT OR IGNORE INTO ItemsList(id, item, quantity) VALUES (?, ?, ?)";
        String updateSQL = "UPDATE ItemsList SET quantity = quantity + ? WHERE item = ?";

        try {
            // Connect to the database
            conn = DBConnect.getConnection();

            // Check if item already exists
            selectStatement = conn.prepareStatement(selectSQL);
            selectStatement.setString(1, item);
            ResultSet rs = selectStatement.executeQuery();

            if (rs.next()) {
                // Item already exists, so update quantity
                System.out.println("item already exists in db! update the item instead.");
                UpdateRecords ur = new UpdateRecords();
                try {
                    if (selectStatement != null) {
                        selectStatement.close();
                    }
                    if (pstatement != null) {
                        pstatement.close();
                    }
                    if (conn != null) {
                        conn.close();
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }
                ur.addToItemsList(id, item, quantity);
                return;

            } else {
                //Item doesn't exist, so insert it
                pstatement = conn.prepareStatement(sql);
                pstatement.setInt(1, id);
                pstatement.setString(2, item);
                pstatement.setInt(3, quantity);
                pstatement.executeUpdate();
            }

        } catch (SQLException e) {
            System.out.println("An error occurred: " + e.getMessage());
        } finally {
            try {
                if (selectStatement != null) {
                    selectStatement.close();
                }
                if (pstatement != null) {
                    pstatement.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public void insertCreds(String username, String password, String role){

          Connection conn = null;
          String sql = "INSERT OR IGNORE INTO Credentials(username, password, role) VALUES(?, ?, ?)";


          try{
              //connect to the database
              conn = DBConnect.getConnection();

              //insert
              PreparedStatement pstatement = conn.prepareStatement(sql);
              pstatement.setString(1, username);
              pstatement.setString(2, password);
              pstatement.setString(3, role);
              pstatement.executeUpdate();

          }catch(SQLException e){
              System.out.println(e.getMessage());
          }finally{
              try{
                  if(conn != null){
                      conn.close();
                  }
              }catch(SQLException e){
                  e.printStackTrace();
              }
          }
    }

    public int countOH() {
        String sql = "SELECT COUNT(*) FROM OrderHistory";
        Connection conn = null;

        try {
            //connect to the database
            conn = DBConnect.getConnection();
            Statement statement = conn.createStatement();

            //print the result
            ResultSet rs = statement.executeQuery(sql);
            ResultSetMetaData rss = rs.getMetaData();
            //print column names
            while (rs.next()) {
                return rs.getInt(1);
            }
            return 0;

        } catch (SQLException e) {
            System.out.println("mysterious error");
            System.out.println(e.getMessage());
            return -1;
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

    }
}