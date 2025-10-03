package soft2412_a1;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.AfterEach;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.*;

public class LoginDashboardTest_2 {
    LoginDashboard logindashboard;

    private ByteArrayInputStream testInput;

    @BeforeEach
    void setUp(){
        logindashboard = new LoginDashboard();

    }

    @AfterEach
    public void tearDown() {
        System.setIn(System.in);
    }

    @Test
    void startLoginasGuestTest() {
        String input = "y";
        ByteArrayInputStream testInput = new ByteArrayInputStream(input.getBytes());
        System.setIn(testInput);

        try {
            UserDisplay ud = logindashboard.startLogin();
            assertTrue(ud instanceof UserDisplay);
        } finally {
            System.setIn(System.in);
        }
    }
    @Test
    void startLoginasAdmin(){
        String input = "n\nadminuser\nadminpass\n";
        testInput = new ByteArrayInputStream(input.getBytes());
        System.setIn(testInput);

        UserDisplay ud = logindashboard.startLogin();
        assertTrue(ud instanceof AdminDisplay);
    }

    @Test
    void checkCredentials(){
        String role = logindashboard.checkCredentials("mmoh", "0000");
        assertNull(role);

        String role2 = logindashboard.checkCredentials("mmmmm", "0000");
        assertNull(role2);
    }

}
