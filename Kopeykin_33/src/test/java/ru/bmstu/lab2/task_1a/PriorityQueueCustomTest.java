package ru.bmstu.lab2.task_1a;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;

class PriorityQueueCustomTest {

    private PriorityQueueCustom<Integer> queue;

    @BeforeEach
    void setUp() {
        queue = new PriorityQueueCustom<>();
    }

    @Test
    void shouldReturnSizeZeroWhenQueueIsCreated() {
        Assertions.assertEquals(0, queue.size());
        Assertions.assertTrue(queue.isEmpty());
    }

    @Test
    void shouldThrowExceptionWhenPollingFromEmptyQueue() {
        Assertions.assertThrows(NoSuchElementException.class, () -> queue.poll());
    }

    @Test
    void shouldThrowExceptionWhenPeekingEmptyQueue() {
        Assertions.assertThrows(NoSuchElementException.class, () -> queue.peek());
    }

    @Test
    void shouldAddElementAndReturnItWhenPeekIsCalled() {
        queue.add(10);
        Assertions.assertEquals(10, queue.peek());
        Assertions.assertEquals(1, queue.size());
    }

    @Test
    void shouldKeepMinElementAtRootWhenMultipleElementsAdded() {
        queue.add(5);
        queue.add(1);
        queue.add(10);
        Assertions.assertEquals(1, queue.peek());
    }

    @Test
    void shouldReturnElementsInNonDecreasingOrderWhenPolled() {
        queue.add(3);
        queue.add(1);
        queue.add(2);
        Assertions.assertEquals(1, queue.poll());
        Assertions.assertEquals(2, queue.poll());
        Assertions.assertEquals(3, queue.poll());
    }

    @Test
    void shouldHandleNegativeNumbersCorrectly() {
        queue.add(-5);
        queue.add(-10);
        queue.add(0);
        Assertions.assertEquals(-10, queue.poll());
    }

    @Test
    void shouldResizeArrayWhenCapacityIsExceeded() {
        for (int i = 20; i > 0; i--) {
            queue.add(i);
        }
        Assertions.assertEquals(20, queue.size());
        Assertions.assertEquals(1, queue.peek());
    }

    @Test
    void shouldBeEmptyAfterAllElementsPolled() {
        queue.add(5);
        queue.add(10);
        queue.poll();
        queue.poll();
        Assertions.assertTrue(queue.isEmpty());
    }

    @Test
    void shouldHandleDuplicatesCorrectly() {
        queue.add(5);
        queue.add(5);
        Assertions.assertEquals(5, queue.poll());
        Assertions.assertEquals(5, queue.poll());
        Assertions.assertTrue(queue.isEmpty());
    }
}