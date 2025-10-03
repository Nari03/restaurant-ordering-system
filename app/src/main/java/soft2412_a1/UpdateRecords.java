package soft2412_a1;

import java.sql.*;
import java.util.*;

class UpdateRecords{

    public void UpdateItemsName(String updatedName, String currentName) throws SQLException {
        Connection conn = null;
        String updateSQL = "UPDATE Items SET name = ? WHERE name = ?";

        try {
            //connect to the database
            conn = DBConnect.getConnection();

            //check if the new name already exists
            //i initially had name as a pk but it kept giving me sql errors
            if (!isNameUnique(updatedName)) {
                System.out.println("The new name already exists. Please enter a different name.");
                return; //stop the update operation
            }

            //update
            PreparedStatement pstatement = conn.prepareStatement(updateSQL);
            pstatement.setString(1, updatedName);
            pstatement.setString(2, currentName);
            pstatement.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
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

    public boolean isNameUnique(String name) throws SQLException {
        Connection conn = null;
        String query = "SELECT COUNT(*) FROM Items WHERE name = ?";

        try {
            conn = DBConnect.getConnection();
            PreparedStatement statement = conn.prepareStatement(query);
            statement.setString(1, name);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                int count = resultSet.getInt(1);
                return count == 0;
            }
        } finally {
            if (conn != null) {
                conn.close();
            }
        }

        return false;
    }

    public void UpdateItemsDesc(String desc, String name){

        Connection conn = null;
        String updateSQL = "UPDATE Items SET description = ? WHERE name = ?";

        try{
            //connect to the database
            conn = DBConnect.getConnection();

            //update
            PreparedStatement pstatement = conn.prepareStatement(updateSQL);
            pstatement.setString(1, desc);
            pstatement.setString(2, name);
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
    public void UpdateItemsPrice(float price, String name){

            Connection conn = null;
            String updateSQL = "UPDATE Items SET price = ? WHERE name = ?";

            try{
                //connect to the database
                conn = DBConnect.getConnection();

                //update
                PreparedStatement pstatement = conn.prepareStatement(updateSQL);
                pstatement.setFloat(1, price);
                pstatement.setString(2, name);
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

    public void addToItemsList(int id, String item, int quantity){
        //NOTE: this is for existing products in itemslist. this just adds to te quantity
        Connection conn = null;
        PreparedStatement selectStatement = null;
        PreparedStatement pstatement = null;
        System.out.printf("Quantity given: %d\n", quantity);

        String updateSQL = "UPDATE ItemsList SET quantity = quantity + ? WHERE item = ?";


        try{
            //connect to the database
            conn = DBConnect.getConnection();

            //update
            pstatement = conn.prepareStatement(updateSQL);
            pstatement.setInt(1, quantity); //q + q
            pstatement.setString(2, item);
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

    public void UpdateOHisComplete(int id, String bool){
        //this updates the isComplete attribute to whatever u set it to

        InsertRecords ir = new InsertRecords();
        if (ir.countOH() <= 0) {
            return; //nothing to update in this case
        }

        Connection conn = null;
        String updateSQL = "UPDATE OrderHistory SET isComplete = ? WHERE id = ?";

        try{
            //connect to the database
            conn = DBConnect.getConnection();

            //update
            PreparedStatement pstatement = conn.prepareStatement(updateSQL);
            pstatement.setString(1, bool);
            pstatement.setInt(2, id);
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

    public void UpdateOHTotal(int id, double total){
        //this updates the isComplete attribute to whatever u set it to

        InsertRecords ir = new InsertRecords();
        if (ir.countOH() <= 0) {
            return; //nothing to update in this case
        }

        Connection conn = null;
        String updateSQL = "UPDATE OrderHistory SET total_amount = ? WHERE id = ?";

        try{
            //connect to the database
            conn = DBConnect.getConnection();

            //update
            PreparedStatement pstatement = conn.prepareStatement(updateSQL);
            pstatement.setDouble(1, total);
            pstatement.setInt(2, id);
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

}