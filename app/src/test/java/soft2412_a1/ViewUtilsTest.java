package soft2412_a1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ViewUtilsTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();

    @BeforeEach
    void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @Test
    void testDisplayMenu_ValidInput() {
        // Arrange
        String[] options = {"Option 1", "Option 2"};
        String input = "1\n";  // Simulate user input
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        // Act
        int selection = ViewUtils.displayMenu("Header", options, "Prompt");

        // Assert
        assertEquals(1, selection);

    }

    @Test
    void testDisplayMenu_ValidInput2() {
        // Arrange
        String[] options = {"Option 1", "Option 2"};
        String input = "3\n";  // Simulate user input
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        // Act
        int selection = ViewUtils.displayMenu("Header", options, "Prompt");
        assertEquals(-1, selection);


    }

    @Test
    void testGetInput_ValidInput() {
        // Arrange
        String input = "42\n";  // Simulate user input
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        int response = ViewUtils.getInput("Prompt");
        assertEquals(42, response);
    }
    @Test
    void testGetInput_InvalidInput() {
        // Arrange
        String input = "invalid\n42\n";  // Simulate invalid input followed by valid input
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        int response = ViewUtils.getInput("Prompt");
        assertEquals(42, response);
    }
    @Test
    void testConfirmDeliveryOrPickup_Delivery() {
        String inputDelivery = "1\n";
        System.setIn(new ByteArrayInputStream(inputDelivery.getBytes()));
        ViewUtils.confirmDeliveryOrPickup();

    }
    @Test
    void testConfirmDeliveryOrPickup_Delivery2() {
        String inputDelivery = "2\n";
        System.setIn(new ByteArrayInputStream(inputDelivery.getBytes()));
        ViewUtils.confirmDeliveryOrPickup();

    }
    @Test
    void testConfirmDeliveryOrPickup_Delivery3() {
        String inputDelivery = "3\n";
        System.setIn(new ByteArrayInputStream(inputDelivery.getBytes()));
        ViewUtils.confirmDeliveryOrPickup();

    }
    @Test
    public void testDisplayMessage() {

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
        String username = "John";
        int id = 123;
        ViewUtils.displayMessage(username, id);
        String printedMessage = outputStream.toString().trim();  // Trim to remove leading/trailing whitespace

        String expectedMessage = "Dear John (order id 123), Thank You for your order.";
        assertEquals(expectedMessage, printedMessage);
    }
}
