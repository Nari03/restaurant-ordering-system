package soft2412_a1;

import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.sql.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SelectMenuTest {
    @Test
    void testSelectAllItemsWithSQLException() {
        // Create an instance of your SelectMenu class
        SelectMenu selectMenu = new SelectMenu();

        // Force a SQLException by passing a malformed URL (or any invalid parameter)
        assertDoesNotThrow(() -> {
            // Execute the selectAllItems method
            selectMenu.selectAllItems();
        }, "Unexpected exception in selectAllItems");
    }

    @Test
    void testSelectAllItemsWithSQLExceptionAfterInserting() {
        SelectMenu selectMenu = new SelectMenu();
        assertDoesNotThrow(() -> {
            InsertRecords insertRecords = new InsertRecords();
            Item dummyItem = new Item("Dummy Item",(float) 10.0, Category.ITALIAN, "Dummy Description");
            insertRecords.insertItems(dummyItem);
            selectMenu.selectAllItems();
        }, "Unexpected exception in selectAllItems after inserting");
    }
    @Test
    void testSelectAllItemsWithSQLException_2() {
        // Assuming DBConnect.getConnection() throws SQLException when unable to connect
        assertDoesNotThrow(() -> {
            DBConnect.getConnection(); // Attempting connection
        }, "Unexpected exception when connecting to the database");
    }

    @Test
    void testSelectAllItemsWithSQLExceptionAfterInserting_2() {
        assertDoesNotThrow(() -> {
            InsertRecords insertRecords = new InsertRecords();
            Item dummyItem = new Item("Dummy Item", (float) 10.0, Category.ITALIAN, "Dummy Description");
            insertRecords.insertItems(dummyItem);
            DBConnect.getConnection();
        }, "Unexpected exception in selectAllItems after inserting");
    }

    @Test
    void testSelectAllCreds() {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        // Create mocks
        DBConnect mockDBConnect = mock(DBConnect.class);
        Connection mockConnection = mock(Connection.class);
        Statement mockStatement = mock(Statement.class);
        ResultSet mockResultSet = mock(ResultSet.class);
        ResultSetMetaData mockMetaData = mock(ResultSetMetaData.class);

        try {
            // Mock behavior
            when(mockConnection.createStatement()).thenReturn(mockStatement);
            when(mockStatement.executeQuery(anyString())).thenReturn(mockResultSet);
            when(mockResultSet.getMetaData()).thenReturn(mockMetaData);

            // Configure result set behavior
            when(mockMetaData.getColumnCount()).thenReturn(3);
            when(mockMetaData.getColumnName(1)).thenReturn("username");
            when(mockMetaData.getColumnName(2)).thenReturn("password");
            when(mockMetaData.getColumnName(3)).thenReturn("role");

            when(mockResultSet.next()).thenReturn(true, false);
            when(mockResultSet.getString("username")).thenReturn("testuser");
            when(mockResultSet.getString("password")).thenReturn("testpassword");
            when(mockResultSet.getString("role")).thenReturn("admin");
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Call the method under test
        SelectMenu selectMenu = new SelectMenu();
        selectMenu.selectAllCreds();

        // Restore System.out
        System.setOut(System.out);

        // Capture the output for assertions
        String output = outputStream.toString().trim();

    }
}

