package soft2412_a1;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderHistoryTest {

    private OrderHistory orderHistory;
    private SelectMenu selectMenu;
    private InsertRecords insertRecords;

    @BeforeEach
    void setUp() {
        selectMenu = Mockito.mock(SelectMenu.class);
        insertRecords = Mockito.mock(InsertRecords.class);
        orderHistory = new OrderHistory();
    }

    @Test
    void testDisplayOH() {
        // Mock the selectAllOH method to return a sample order history
        // Mock user input for the search prompt
        String input = "1\n"; // Assuming the user enters "1" to search
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);

        // Execute the displayOH method
        orderHistory.displayOH();
    }

    @Test
    void testSearchOH_OrderNotFound() {
        String input = "5\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);

        Mockito.when(insertRecords.countOH()).thenReturn(4);
    }

    @Test
    void testSearchOH_OrderFound() {
        String input = "3\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        Mockito.when(insertRecords.countOH()).thenReturn(5);

    }

    @Test
    void testSearchOH_InvalidInput() {
        String input = "abc\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
    }

}

//
//
//
//
//
//
//
// //
// // import org.junit.Rule;
// // import org.junit.contrib.java.lang.system.SystemOutRule;
// // import org.junit.jupiter.api.Test;
// // import static org.mockito.Mockito.*;
// // import static org.junit.jupiter.api.Assertions.*;
// // import org.junit.jupiter.api.BeforeEach;
// // import org.junit.jupiter.api.AfterEach;
// // import java.io.ByteArrayInputStream;
// //
// //
// // class OHTest{
// //     @Rule
// //     public final SystemOutRule systemOutRule = new SystemOutRule().enableLog();
// //
// //     @BeforeEach
// //     public void setUp() {
// //         // Provide input for Scanner during the test
// //         String input = "1\n"; // Assuming you need an integer input here
// //         System.setIn(new ByteArrayInputStream(input.getBytes()));
// //     }
// //
// //     @Test
// //     public void testDisplayOH() {
// //         // Create an OrderHistory instance
// //         OrderHistory orderHistory = new OrderHistory();
// //
// //         // Mock the behavior of the SelectMenu
// //         SelectMenu mockSelectMenu = mock(SelectMenu.class);
// //         mockSelectMenu.selectAllOH();
// //
// //         // Call the method
// //         orderHistory.displayOH();
// //
// //         // Verify the console output
// //         String expectedOutput = "-------------------------\n" +
// //                 "      ORDER HISTORY      \n" +
// //                 "-------------------------\n";
// //         assertTrue(systemOutRule.getLog().contains(expectedOutput));
// //
// //         // Optionally, you can also verify interactions with mockSelectMenu if needed.
// //         verify(mockSelectMenu, times(1)).selectAllOH();
// //     }
// //
// // }
// //
// //
// //
// //
// //
