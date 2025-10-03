package soft2412_a1;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UpdateRecordsTest {

    private static UpdateRecords updateRecords;
    private static Connection mockConnection;
    private static PreparedStatement mockPreparedStatement;
    private static ByteArrayOutputStream outputStream;

    @BeforeAll
    static void setUp() {
        updateRecords = new UpdateRecords();

        mockConnection = mock(Connection.class);
        mockPreparedStatement = mock(PreparedStatement.class);

        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    @Test
    void testIsNameUniqueWithUniqueName() {
        UpdateRecords updateRecords = new UpdateRecords();

        assertDoesNotThrow(() -> {
            boolean isUnique = updateRecords.isNameUnique("New Item");
            assertTrue(isUnique);
        }, "Unexpected exception in isNameUnique");
    }

    @Test
    void testIsNameUniqueWithNonUniqueName() {
        UpdateRecords updateRecords = new UpdateRecords();

        assertDoesNotThrow(() -> {
            boolean isUnique = updateRecords.isNameUnique("Garlic Bread");
            assertFalse(isUnique);
        }, "Unexpected exception in isNameUnique");
    }

    @Test
    void testIsNameUniqueWithSQLException() {
        UpdateRecords updateRecords = new UpdateRecords();

        assertDoesNotThrow(() -> {
            updateRecords.isNameUnique("Invalid Name");
        }, "Unexpected exception in isNameUnique");
    }

    @Test
    void isNameUniqueTest_2() throws SQLException {
        boolean unique = updateRecords.isNameUnique("Orange Juice");
        System.out.println(unique);
        assertTrue(unique);
    }

    @Test
    void UpdateItemsDescTest(){
        updateRecords.UpdateItemsDesc("It's made of 100% orange juice!", "Orange Juice");
    }

    @Test
    void UpdateItemsNamesTest() throws SQLException {
        updateRecords.UpdateItemsName("Apple Juice", "Orange Juice");
    }

    @Test
    void UpdateItemsPriceTest() {
        updateRecords.UpdateItemsPrice((float)6.9, "Orange Juice");
    }


    @Test
    void addToItemsListTest(){
        updateRecords.addToItemsList(1, "Orange Juice", 2);
    }

    @Test
    void UpdateOHisCompleteTest(){
        updateRecords.UpdateOHisComplete(1, "true");
    };

    @Test
    void UpdateOHTotalTest(){
        updateRecords.UpdateOHTotal(2, 3.4);
    }
}
