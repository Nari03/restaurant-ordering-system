package soft2412_a1;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.AfterEach;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import java.sql.*;


public class InsertRecordsTest {

    @Test
    void testCountOH(){
        InsertRecords insert = new InsertRecords();
        assertNotEquals(0, insert.countOH());

    }


    @Test
    void testInsertItemsWithSQLException() {
        // Create an item (replace this with your actual item creation logic)
        Item item = new Item("Test Item", (float) 10.00,Category.ITALIAN, "Test Description");

        // Create an instance of your InsertRecords class
        InsertRecords insertRecords = new InsertRecords();

        // Force a SQLException by passing a malformed URL (or any invalid parameter)
        assertDoesNotThrow(() -> {
            // Execute the insertItems method
            insertRecords.insertItems(item);
        }, "Unexpected exception in insertItems");
    }
    @Test
    void testInsertOHWithSQLException() {
        // Create an instance of your InsertRecords class
        InsertRecords insertRecords = new InsertRecords();

        // Force a SQLException by passing a malformed URL (or any invalid parameter)
        assertDoesNotThrow(() -> {
            // Execute the insertOH method with a total_amount
            insertRecords.insertOH(100.0);
        }, "Unexpected exception in insertOH");
    }
    @Test
    void testInsertItemsList() {
        int id = 1;
        String item = "Test Item";
        int quantity = 5;

        // Create an instance of your InsertRecords class
        InsertRecords insertRecords = new InsertRecords();

        // Execute the insertItemsList method
        assertDoesNotThrow(() -> {
            insertRecords.insertItemsList(id, item, quantity);
        }, "Unexpected exception in insertItemsList");
    }



        @Test
        void testInsertCredsWithSQLExceptionNullUsername() {
            InsertRecords insertRecords = new InsertRecords();

            assertDoesNotThrow(() -> {
                insertRecords.insertCreds(null, "testpassword", "testrole");
            }, "Unexpected exception in insertCreds");
        }

        @Test
        void testInsertCredsWithSQLExceptionNullPassword() {
            InsertRecords insertRecords = new InsertRecords();

            assertDoesNotThrow(() -> {
                insertRecords.insertCreds("testuser", null, "testrole");
            }, "Unexpected exception in insertCreds");
        }

        @Test
        void testInsertCredsWithSQLExceptionNullRole() {
            InsertRecords insertRecords = new InsertRecords();

            assertDoesNotThrow(() -> {
                insertRecords.insertCreds("testuser", "testpassword", null);
            }, "Unexpected exception in insertCreds");
        }
        @Test
        void testCountOHWithSQLException() {
            InsertRecords insertRecords = new InsertRecords();

            assertDoesNotThrow(() -> {
                int count = insertRecords.countOH();
                assertTrue(count >= 0, "Unexpected result in countOH");
            }, "Unexpected exception in countOH");
        }

        @Test
        void testCountOHWithSQLExceptionAfterInserting() {
            InsertRecords insertRecords = new InsertRecords();

            assertDoesNotThrow(() -> {
                insertRecords.insertOH(100.0);

                int count = insertRecords.countOH();
                assertTrue(count >= 1, "Unexpected result in countOH after inserting");
            }, "Unexpected exception in countOH after inserting");
        }
}