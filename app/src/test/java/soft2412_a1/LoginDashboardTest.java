package soft2412_a1;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.AfterEach;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.*;

public class LoginDashboardTest {
    LoginDashboard logindashboard;

    private ByteArrayInputStream testInput;

    @BeforeEach
    void setUp(){
        logindashboard = new LoginDashboard();

    }

    @AfterEach
    public void tearDown() {
        // Restore the original System.in
        System.setIn(System.in);
    }

    @Test
    void startLoginasGuestTest() {
        String input = "y";
        testInput = new ByteArrayInputStream(input.getBytes());
        System.setIn(testInput);

        UserDisplay ud = logindashboard.startLogin();
        assertTrue(ud instanceof UserDisplay);
    }

    @Test
    void startLoginasGeneralUserTest(){
        String input = "n\nmmoh\n0000\n";
        testInput = new ByteArrayInputStream(input.getBytes());
        System.setIn(testInput);
    }

    @Test
    void startLoginasAdmin(){
        String input = "n\nadminuser\nadminpass\n";
        testInput = new ByteArrayInputStream(input.getBytes());
        System.setIn(testInput);

        UserDisplay ud = logindashboard.startLogin();
        assertTrue(ud instanceof AdminDisplay);
    }

}
