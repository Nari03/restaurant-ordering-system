package soft2412_a1;


import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

public class PopulateTablesTest {

    @Test
    public void testPopulateCredentials() {
        PopulateTables populateTables = new PopulateTables();
        populateTables.PopulateCredentials();
        List<GeneralUser> userList = populateTables.getUserList();
//        assertNotNull(userList);
//        assertEquals(5, userList.size());
    }
}
