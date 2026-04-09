package com.example;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class AppTest {
    App app = new App();
    @Test
    public void testLogic() {
        assertTrue(app.andLogic(true, true));
        assertTrue(app.orLogic(true, false));
        assertFalse(app.notLogic(true));
    }
}
