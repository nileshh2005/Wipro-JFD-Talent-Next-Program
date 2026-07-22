package com.wipro.test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import org.junit.jupiter.api.Test;
import com.wipro.task.DailyTasks;

public class TestSort {

    @Test
    public void testSortValues_UnsortedArray() {
        DailyTasks dailyTasks = new DailyTasks();
        int[] input = {5, 3, 8, 1, 2};
        int[] expected = {1, 2, 3, 5, 8};
        int[] result = dailyTasks.sortValues(input);
        assertArrayEquals(expected, result);
    }

    @Test
    public void testSortValues_AlreadySortedArray() {
        DailyTasks dailyTasks = new DailyTasks();
        int[] input = {10, 20, 30, 40};
        int[] expected = {10, 20, 30, 40};
        int[] result = dailyTasks.sortValues(input);
        assertArrayEquals(expected, result);
    }

    @Test
    public void testSortValues_EmptyArray() {
        DailyTasks dailyTasks = new DailyTasks();
        int[] input = {};
        int[] expected = {};
        int[] result = dailyTasks.sortValues(input);
        assertArrayEquals(expected, result);
    }

    @Test
    public void testSortValues_WithNegativeNumbers() {
        DailyTasks dailyTasks = new DailyTasks();
        int[] input = {-3, 0, -10, 5, 2};
        int[] expected = {-10, -3, 0, 2, 5};
        int[] result = dailyTasks.sortValues(input);
        assertArrayEquals(expected, result);
    }
}
