package soft2412_a1;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.*;


class CreateTablesTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();

    @BeforeEach
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    public void restoreStreams() {
        System.setOut(System.out);
    }

    @Test
    public void testCreateItemsTable() throws SQLException {
        CreateTables.createItemsTable();

        List<Item> itemList = new ArrayList<Item>() {
        {add(new Item("Garlic Bread",(float) 3.25, Category.APPETIZER, "Toasted bread with garlic and herbs"));}};
        Menu menu = new Menu(itemList);



        // Check if table exists
        try (Connection conn = DBConnect.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT name FROM sqlite_master WHERE type='table' AND name='Items'")) {
            assertTrue(rs.next());
        }

        // Check if records were inserted
        try (Connection conn = DBConnect.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Items")) {
            assertTrue(rs.next());
            assertEquals("Garlic Bread", rs.getString("name"));
        }
    }

    @Test
    public void testCreateOHTable() throws SQLException {
        CreateTables.createOHTable();

        try (Connection conn = DBConnect.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT name FROM sqlite_master WHERE type='table' AND name='OrderHistory'")) {
            assertTrue(rs.next());
        }

        try (Connection conn = DBConnect.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM OrderHistory")) {
            assertTrue(rs.next());
            assertEquals(1, rs.getInt("id"));
        }
    }

    @Test
    public void testCreateItListTable() throws SQLException {
        CreateTables.createItListTable();

        try (Connection conn = DBConnect.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT name FROM sqlite_master WHERE type='table' AND name='ItemsList'")) {
            assertTrue(rs.next());
        }

        try (Connection conn = DBConnect.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM ItemsList")) {
            assertTrue(rs.next());
            assertEquals(1, rs.getInt("id"));
        }
    }

    @Test
    public void testCreateCredsTable() throws SQLException {
        CreateTables.createCredsTable();

        try (Connection conn = DBConnect.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT name FROM sqlite_master WHERE type='table' AND name='Credentials'")) {
            assertTrue(rs.next());
        }

        try (Connection conn = DBConnect.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Credentials")) {
            assertTrue(rs.next());
            assertEquals("username", rs.getString("username"));
        }
    }
}

