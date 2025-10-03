package soft2412_a1;

import java.sql.*;

class DeleteRecords{
    public void deleteItems(Item item){
        String name = item.getName();

        Connection conn = null;
        PreparedStatement selectStatement = null;
        PreparedStatement deleteStatement = null;

        String selectSQL = "SELECT * FROM Items WHERE name = ?";
        String deleteSQL = "DELETE FROM Items WHERE name = ?";



        try{
            //Connect to the database
            conn = DBConnect.getConnection();

            //Check if name exists in db!!
            selectStatement = conn.prepareStatement(selectSQL);
            selectStatement.setString(1,name);
            ResultSet rs = selectStatement.executeQuery();

            if(!rs.next()){
                System.out.println("Sorry! We dont provide " + name); //Item name doesnt exist in db
                System.out.println();
                return;
            }

            //If we got here, the item does indeed exist.
            deleteStatement = conn.prepareStatement(deleteSQL);
            deleteStatement.setString(1, name);
            deleteStatement.executeUpdate();
            System.out.println("Item with name '" + name + "' deleted successfully.");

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