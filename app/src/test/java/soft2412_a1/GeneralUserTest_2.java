package soft2412_a1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GeneralUserTest_2 {

    private GeneralUser generalUser;

    @BeforeEach
    void setUp() {
        generalUser = new GeneralUser(1, 5, "John Doe", "john@example.com", "johndoe", "password123");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals(1, generalUser.getUserID());
        assertEquals("johndoe", generalUser.getUsername());
        assertEquals("John Doe", generalUser.getName());
    }

    @Test
    void testInsertIntoCredsTable() {
        // Create a mock for InsertRecords
        InsertRecords insertRecords = mock(InsertRecords.class);

        // Inject the mock into the GeneralUser object
        generalUser.insertIntoCredsTable();
    }

    @Test
    void testContact(){
        assertEquals("john@example.com", generalUser.getContact());
    }

    @Test
    void testPassword(){
        assertEquals("password123", generalUser.getPassword());
    }
}

