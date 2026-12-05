package ru.bmstu.lab2.task_3a;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import java.util.Collections;

class TopKFinderTest {

    @Test
    void shouldReturnEmptyListWhenKIsZero() {
        List<Integer> result = TopKFinder.topK(Arrays.asList(1, 2, 3), 0);
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    void shouldReturnEmptyListWhenInputIsEmpty() {
        List<Integer> result = TopKFinder.topK(Collections.<Integer>emptyList(), 3);
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    void shouldReturnAllElementsWhenKIsGreaterThanSize() {
        List<Integer> result = TopKFinder.topK(Arrays.asList(1, 2), 5);
        Assertions.assertEquals(2, result.size());
    }

    @Test
    void shouldReturnTopKElementsCorrectly() {
        List<Integer> input = Arrays.asList(5, 1, 10, 3, 2);
        List<Integer> result = TopKFinder.topK(input, 2);
        // Очередь извлечет 5, затем 10
        Assertions.assertTrue(result.containsAll(Arrays.asList(5, 10)));
    }

    @Test
    void shouldHandleNegativeNumbersForTopK() {
        List<Integer> input = Arrays.asList(-10, -5, -1, -20);
        List<Integer> result = TopKFinder.topK(input, 2);
        Assertions.assertTrue(result.containsAll(Arrays.asList(-5, -1)));
    }

    @Test
    void shouldHandleDuplicatesCorrectly() {
        List<Integer> input = Arrays.asList(5, 5, 1, 1);
        List<Integer> result = TopKFinder.topK(input, 2);
        Assertions.assertTrue(result.containsAll(Arrays.asList(5, 5)));
    }

    @Test
    void shouldWorkWithStrings() {
        List<String> input = Arrays.asList("apple", "zebra", "banana", "yak");
        List<String> result = TopKFinder.topK(input, 2);
        Assertions.assertTrue(result.containsAll(Arrays.asList("yak", "zebra")));
    }

    @Test
    void shouldReturnCorrectSize() {
        List<Integer> result = TopKFinder.topK(Arrays.asList(1, 2, 3, 4, 5, 6), 3);
        Assertions.assertEquals(3, result.size());
    }

    @Test
    void shouldKeepStateValidWhenInputIsAlreadySortedAscending() {
        List<Integer> result = TopKFinder.topK(Arrays.asList(1, 2, 3, 4), 2);
        Assertions.assertTrue(result.containsAll(Arrays.asList(3, 4)));
    }

    @Test
    void shouldKeepStateValidWhenInputIsAlreadySortedDescending() {
        List<Integer> result = TopKFinder.topK(Arrays.asList(4, 3, 2, 1), 2);
        Assertions.assertTrue(result.containsAll(Arrays.asList(3, 4)));
    }
}