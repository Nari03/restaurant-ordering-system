package soft2412_a1;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;


public class CreateTables {

    public static void createItemsTable() {
        Connection connection = null;
        Statement statement = null;


       String createTableSQL = "DROP TABLE IF EXISTS Items;" +
                               "CREATE TABLE IF NOT EXISTS Items (" +
                               "name VARCHAR(20), " +
                               "category VARCHAR(20), " +
                               "description VARCHAR(200), " +
                               "price FLOAT)";


       try {
            connection = DBConnect.getConnection();
            statement = connection.createStatement();

             //Execute each line of sql by semicolon
                String[] sqlStatements = createTableSQL.split(";");
                for (String sql : sqlStatements) {
                    statement.execute(sql);
                }

       }catch (SQLException e) {
           e.getMessage();
           } finally {
               try {
                   if (statement != null) {
                       statement.close();
                   }
                   if (connection != null) {
                       connection.close();
                   }
               } catch (SQLException e) {
                   e.printStackTrace();
               }
           }
       }


    public static void createOHTable() {
       //NOTE: this is to create a new cart
       Connection connection = null;
       Statement statement = null;

       String createTableSQL = "CREATE TABLE IF NOT EXISTS OrderHistory (" +
                               "id INTEGER PRIMARY KEY, " +
                               "date DATE, " +
                               "isComplete String, " + //This is to check if it is a complete purchase
                               "total_amount FLOAT)";

        //Inserts
       String insetItemSQL = "INSERT OR IGNORE INTO OrderHistory (id, date, isComplete, total_amount) VALUES" +
                             " ('1', '20-08-2023 00:00:08', 'yes', '24.99'), " +
                             " ('2', '27-08-2023 21:31:14', 'yes', '15.50') " ;


       try {
            connection = DBConnect.getConnection();
            statement = connection.createStatement();

             //Execute each line of sql by semicolon
                String[] sqlStatements = createTableSQL.split(";");
                for (String sql : sqlStatements) {
                    statement.execute(sql);
                }

                statement.executeUpdate(insetItemSQL);

       }catch (SQLException e) {
                   e.getMessage();
                   } finally {
                       try {
                           if (statement != null) {
                               statement.close();
                           }
                           if (connection != null) {
                               connection.close();
                           }
                       } catch (SQLException e) {
                           e.printStackTrace();
                       }
                   }
               }

    public static void createItListTable() {
    Connection connection = null;
    Statement statement = null;

    String createTableSQL = "DROP TABLE IF EXISTS ItemsList;" +
                            "CREATE TABLE ItemsList (" +
                            "id INTEGER REFERENCES OrderHistory," +
                            "item VARCHAR(20) REFERENCES Items(name), " +
                            "quantity int," +
                            "PRIMARY KEY(id, item))";

       //Inserts
       String insetItemSQL = "INSERT OR IGNORE INTO ItemsList (id, item, quantity) VALUES" +
                             " ('1', 'Pasta', '1'), " +
                             " ('1', 'IceCream', '1'), " +
                             " ('2', 'Burger', '1') " ;


       try {
            connection = DBConnect.getConnection();
            statement = connection.createStatement();

             //Execute each line of sql by semicolon
                String[] sqlStatements = createTableSQL.split(";");
                for (String sql : sqlStatements) {
                    statement.execute(sql);
                }

                statement.executeUpdate(insetItemSQL);

       }catch (SQLException e) {
                   e.getMessage();
                   } finally {
                       try {
                           if (statement != null) {
                               statement.close();
                           }
                           if (connection != null) {
                               connection.close();
                           }
                       } catch (SQLException e) {
                           e.printStackTrace();
                       }
                   }
               }



    public static void createCredsTable() {
        Connection connection = null;
        Statement statement = null;

        String createTableSQL = "DROP TABLE IF EXISTS Credentials;" +
                                "CREATE TABLE IF NOT EXISTS Credentials (" +
                                "username VARCHAR(20) PRIMARY KEY, " +
                                "password VARCHAR(20), " +
                                "role VARCHAR(20) )";

        String insetItemSQL = "INSERT OR IGNORE INTO Credentials (username, password, role) VALUES" +
                              " ('username', 'password', 'customer'), " +
                              " ('adminuser', 'adminpass', 'admin') ";

        try {
            connection = DBConnect.getConnection();
            statement = connection.createStatement();

             //Execute each line of sql by semicolon
                String[] sqlStatements = createTableSQL.split(";");
                for (String sql : sqlStatements) {
                    statement.execute(sql);
                }

                statement.executeUpdate(insetItemSQL);

        } catch (SQLException e) {
           e.getMessage();
           } finally {
               try {
                   if (statement != null) {
                       statement.close();
                   }
                   if (connection != null) {
                       connection.close();
                   }
               } catch (SQLException e) {
                   e.printStackTrace();
               }
           }
       }


}


