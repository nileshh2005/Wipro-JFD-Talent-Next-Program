package com.wipro.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import com.wipro.task.DailyTasks;

public class TestStringConcat {

    @Test
    public void testDoStringConcat_StandardStrings() {
        DailyTasks dailyTasks = new DailyTasks();
        String result = dailyTasks.doStringConcat("Hello", "World");
        assertEquals("Hello World", result);
    }

    @Test
    public void testDoStringConcat_EmptyStrings() {
        DailyTasks dailyTasks = new DailyTasks();
        String result = dailyTasks.doStringConcat("", "");
        assertEquals(" ", result);
    }

    @Test
    public void testDoStringConcat_WithSpaces() {
        DailyTasks dailyTasks = new DailyTasks();
        String result = dailyTasks.doStringConcat("Hello ", " World");
        assertEquals("Hello   World", result);
    }
}
