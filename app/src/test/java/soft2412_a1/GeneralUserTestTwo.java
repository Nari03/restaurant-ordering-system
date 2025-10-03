package soft2412_a1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GeneralUserTestTwo {

    private GeneralUser_2 generalUser;

    @BeforeEach
    void setUp() {
        generalUser = new GeneralUser_2(1, 5, "John Doe", "john@example.com", "johndoe", "password123");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals(1, generalUser.getUserID());
        assertEquals("johndoe", generalUser.getUserName());
    }

    @Test
    void testInsertIntoCredsTable() {
        // Create a mock for InsertRecords
        InsertRecords insertRecords = mock(InsertRecords.class);

        // Inject the mock into the GeneralUser object
        generalUser.insertIntoCredsTable();
    }

    @Test
    void testGetUserName() {
        assertEquals("johndoe", generalUser.getUserName());
    }
}

