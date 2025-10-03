package soft2412_a1;

import java.sql.*;

public class SelectMenu {

    public void selectAllCreds() {
        String sql = "SELECT * FROM Credentials";
        Connection conn = null;

        try {
            //connect to the database
            conn = DBConnect.getConnection();
            Statement statement = conn.createStatement();

             //print the result
             ResultSet rs = statement.executeQuery(sql);
             ResultSetMetaData rss = rs.getMetaData();
              //print column names
             for (int i = 1; i <= rss.getColumnCount(); i++) {
                 System.out.print(rss.getColumnName(i) + "\t");
             }
             System.out.println(); //move to the next line for data

              while (rs.next()) {
                  System.out.println(
                      rs.getString("username") + "\t" +
                      rs.getString("password") + "\t" +
                      rs.getString("role")
                  );
              }

        } catch (SQLException e) {
            System.out.println("mysterious error");
            System.out.println(e.getMessage());
            return;
        }

        try {
            if (conn != null) {
                conn.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public void selectAllItems() {
        String sql = "SELECT * FROM Items";
        Connection conn = null;

        try {
            //connect to the database
            conn = DBConnect.getConnection();
            Statement statement = conn.createStatement();

             //print the result
             ResultSet rs = statement.executeQuery(sql);
             ResultSetMetaData rss = rs.getMetaData();
                System.out.println("\n");
                System.out.println("----------------");
                System.out.println("      MENU      ");
                System.out.println("----------------");

               System.out.println(); //move to the next line for data
              while (rs.next()) {
                  System.out.println(
                      rs.getString("name") + " (" +
                      rs.getString("category") + "): " +
                      rs.getDouble("price") + "\n" +
                      rs.getString("description") + "\n"

                  );
              }


        } catch (SQLException e) {
            System.out.println("mysterious error");
            System.out.println(e.getMessage());
            return;
        }

        try {
//         closing connection
            if (conn != null) {
                conn.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
    public void selectAllOH() {
        String sql = "SELECT * FROM OrderHistory";
        Connection conn = null;

        try {
            //connect to the database
            conn = DBConnect.getConnection();
            Statement statement = conn.createStatement();

             //print the result
             ResultSet rs = statement.executeQuery(sql);
             ResultSetMetaData rss = rs.getMetaData();
             //print column names
             for (int i = 1; i <= rss.getColumnCount(); i++) {
                 if (i == 2) {
                     System.out.print(rss.getColumnName(i) + "\t\t\t");
                 }
                 else {
                     System.out.print(rss.getColumnName(i) + "\t");
                 }
             }
             System.out.println(); //move to the next line for data

              while (rs.next()) {
                  System.out.println(
                      rs.getString("id") + "\t" +
                      rs.getString("date") + "\t" + //made this string cuz of the dashes
                      rs.getString("isComplete") + "\t\t" +
                      rs.getDouble("total_amount")
                  );
              }


        } catch (SQLException e) {
            System.out.println("mysterious error");
            System.out.println(e.getMessage());
            return;
        }

        try {
            if (conn != null) {
                conn.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public void orderCompleted(String username, int order_id) {
        // adding code to confirm delivery or pickup
        ViewUtils.confirmDeliveryOrPickup();
        ViewUtils.displayMessage(username, order_id);

        String sql = "SELECT date, total_amount FROM OrderHistory WHERE id = " + order_id + " AND isComplete = 'yes'";
        this.selectCompletedOH(sql, order_id, false);

    }

    public void selectPreviousOrderOH(int id) {
        String sql = "SELECT id, date, total_amount FROM OrderHistory WHERE id = " + id;
        this.selectCompletedOH(sql, id, true);
    }

    public void OHDisplayWithID(ResultSet rs) {
        try {
            while (rs.next()) {
                System.out.println(
                        rs.getString("id") + "\t" +
                        rs.getString("date") + "\t" +
                                rs.getDouble("total_amount")
                );
            }
        } catch (SQLException e) {
            System.out.println("mysterious error");
            System.out.println(e.getMessage());
            return;
        }
    }

    public void OHDisplay(ResultSet rs) {
        try {
            while (rs.next()) {
                System.out.println(
                        rs.getString("date") + "\t" +
                                rs.getDouble("total_amount")
                );
            }
        } catch (SQLException e) {
            System.out.println("mysterious error");
            System.out.println(e.getMessage());
            return;
        }
    }

    public void selectCompletedOH(String sql, int id, boolean displayID) {
        //takes in an input sql string.

        Connection conn = null;

        try {
            //connect to the database
            conn = DBConnect.getConnection();
            Statement statement = conn.createStatement();

            //print the result
            ResultSet rs = statement.executeQuery(sql);
            ResultSetMetaData rss = rs.getMetaData();
            //print column names
            for (int i = 1; i <= rss.getColumnCount(); i++) {
                if (rss.getColumnName(i).equals("date")) {
                    System.out.print(rss.getColumnName(i) + "\t\t\t");
                }
                else {
                    System.out.print(rss.getColumnName(i) + "\t");
                }
            }
            System.out.println(); //move to the next line for data


            if (displayID) {
                OHDisplayWithID(rs);
            }
            else {
                OHDisplay(rs);
            }
            System.out.println(); //move to the next line for data

        } catch (SQLException e) {
            System.out.println("mysterious error");
            System.out.println(e.getMessage());
            return;
        }

        try {
            if (conn != null) {
                conn.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public int selectLargestOH_ID() {
        String sql = "SELECT id FROM OrderHistory ORDER BY id DESC LIMIT 1";
        Connection conn = null;
        int largestId = 0;

        try {
            //connect to the database
            conn = DBConnect.getConnection();
            Statement statement = conn.createStatement();

            //print the result
            ResultSet rs = statement.executeQuery(sql);

            while (rs.next()) {
                largestId = rs.getInt("id");
            }

        } catch (SQLException e) {
            System.out.println("An error occurred: " + e.getMessage());
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return largestId;
    }




   public void selectAllItemsList(int id) {
       String sql = "SELECT * FROM ItemsList WHERE id = ?";
       Connection conn = null;
       PreparedStatement preparedStatement = null;

       try {
           //connect to the database
           conn = DBConnect.getConnection();

           // id = id
           preparedStatement = conn.prepareStatement(sql);
           preparedStatement.setInt(1, id);

           ResultSet rs = preparedStatement.executeQuery();
           ResultSetMetaData rss = rs.getMetaData();

           //print column names
           for (int i = 1; i <= rss.getColumnCount(); i++) {
               System.out.print(rss.getColumnName(i) + "\t");
           }
           System.out.println(); //move to the next line for data

           // Print data
           while (rs.next()) {
               System.out.println(rs.getInt("id") + "\t" + rs.getString("item") + "\t" + rs.getInt("quantity"));
           }

       } catch (SQLException e) {
           System.out.println("An error occurred: " + e.getMessage());
       } finally {
           try {
               if (preparedStatement != null) {
                   preparedStatement.close();
               }
               if (conn != null) {
                   conn.close();
               }
           } catch (SQLException e) {
               e.printStackTrace();
           }
       }
   }

}


