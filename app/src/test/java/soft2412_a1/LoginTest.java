package soft2412_a1;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

import java.util.ArrayList;
import java.util.HashMap;

class LoginTest {

    @Test
    void testStartLogin() {
        // Prepare the input to simulate user interaction
        String userInput = "y\n"; // Simulate a 'y' input
        InputStream in = new ByteArrayInputStream(userInput.getBytes());
        System.setIn(in);

        // Create a LoginDashboard instance
        LoginDashboard loginDashboard = new LoginDashboard();

        // Call the method to test
        UserDisplay result = loginDashboard.startLogin();

        // Assert that the result is not null (indicating successful login)
        assertNotNull(result);
        assertTrue(result instanceof UserDisplay);
    }
}
