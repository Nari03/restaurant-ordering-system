package soft2412_a1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import static org.mockito.Mockito.*;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.io.ByteArrayOutputStream;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class AdminTest {

    @Test
    public void testGetName() {
        Admin admin = new Admin();
        admin.setName("Jane Doe");
        assertEquals("Jane Doe", admin.getName());
    }

    @Test
    public void testGetContact() {
        Admin admin = new Admin();
        admin.setContact("123-456-7890");
        assertEquals("123-456-7890", admin.getContact());
    }

    @Test
    public void testGetUsername() {
        Admin admin = new Admin();
        admin.setUsername("johndoe123");
        assertEquals("johndoe123", admin.getUsername());
    }

    @Test
    public void testGetPassword() {
        Admin admin = new Admin();
        admin.setPassword("secretpassword");
        assertEquals("secretpassword", admin.getPassword());
    }

    @Test
    public void testSetPassword() {
        Admin admin = new Admin();
        admin.setPassword("oldpassword");
        admin.setPassword("newpassword");
        assertEquals("newpassword", admin.getPassword());
    }

    @Test
    public void testAddNewMenuItems() {
        // Create a mock InsertRecords
        InsertRecords mockInsert = mock(InsertRecords.class);
        // Create an Admin instance
        Admin admin = new Admin();
        // Set mockInsert as the dependency of admin
        admin.setInsertRecords(mockInsert);
        // Create a sample Item
        Item testItem = new Item("TestItem", 10.0f, Category.ITALIAN, "TestDescription");
        // Call the method
        admin.addNewMenuItems(testItem);
        // Verify that insertItems was called with the correct argument
        verify(mockInsert, times(1)).insertItems(eq(testItem));
    }

    @Test
    public void testUpdateItemsName()throws SQLException{
        UpdateRecords mockUpdate = mock(UpdateRecords.class);
        Admin admin = new Admin();
        admin.setUpdateRecords(mockUpdate);
        Item testItem = new Item("TestItem", 10.0f, Category.ITALIAN, "TestDescription");
        admin.updateItemsName("newName","oldName");
        try{
            verify(mockUpdate, times(1)).UpdateItemsName(eq("newName"), eq("oldName"));
        }catch(SQLException e){
            System.out.println("error");
        }
    }
    @Test
    public void testUpdateItemsPrice() {
        UpdateRecords mockUpdate = mock(UpdateRecords.class);
        Admin admin = new Admin();
        admin.setUpdateRecords(mockUpdate);
        admin.updateItemsPrice(15.0f, "TestItem");
        verify(mockUpdate, times(1)).UpdateItemsPrice(eq(15.0f), eq("TestItem"));

    }
    @Test
    public void testUpdateItemsDesc() {
        UpdateRecords mockUpdate = mock(UpdateRecords.class);
        Admin admin = new Admin();
        admin.setUpdateRecords(mockUpdate);
        admin.updateItemsDesc("New Description", "TestItem");
        verify(mockUpdate, times(1)).UpdateItemsDesc(eq("New Description"), eq("TestItem"));
    }
    @Test
    public void testRemoveItems() {
        DeleteRecords mockDelete = mock(DeleteRecords.class);
        Admin admin = new Admin();
        admin.setDeleteRecords(mockDelete);
        Item testItem = new Item("TestItem", 10.0f, Category.ITALIAN, "TestDescription");
        admin.removeItems(testItem);
        verify(mockDelete, times(1)).deleteItems(eq(testItem));
    }

}

