package com.wipro.test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.Test;
import com.wipro.task.DailyTasks;

public class TestCheckPresence {

    @Test
    public void testCheckPresence_SubStringIsPresent() {
        DailyTasks dailyTasks = new DailyTasks();
        assertTrue(dailyTasks.checkPresence("Wipro Technologies", "Tech"));
        assertTrue(dailyTasks.checkPresence("JUnit testing", "Unit"));
    }

    @Test
    public void testCheckPresence_SubStringIsNotPresent() {
        DailyTasks dailyTasks = new DailyTasks();
        assertFalse(dailyTasks.checkPresence("Wipro Technologies", "Java"));
        assertFalse(dailyTasks.checkPresence("JUnit testing", "assert"));
    }
}
