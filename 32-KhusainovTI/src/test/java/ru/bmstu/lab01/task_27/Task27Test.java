package ru.bmstu.lab01.task_27;

import java.math.BigInteger;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Task27Test {

    @Test
    void shouldCalculateSumOfSquares() {
        int[] numbers = {1, 2, 3};
        BigInteger actualSum = Task27.calculateSumOfSquares(numbers);
        assertEquals(BigInteger.valueOf(14), actualSum);
    }

    @Test
    void shouldWorkWithNegativeNumbers() {
        int[] numbers = {-2, -3};
        BigInteger actualSum = Task27.calculateSumOfSquares(numbers);
        assertEquals(BigInteger.valueOf(13), actualSum);
    }

    @Test
    void shouldWorkWithZeros() {
        int[] numbers = {0, 0, 0};
        BigInteger actualSum = Task27.calculateSumOfSquares(numbers);
        assertEquals(BigInteger.ZERO, actualSum);
    }

    @Test
    void shouldCalculateSumOfSquaresAboveLongMaximum() {
        int[] numbers = {Integer.MIN_VALUE, Integer.MIN_VALUE};
        BigInteger expected = new BigInteger("9223372036854775808");
        assertEquals(expected, Task27.calculateSumOfSquares(numbers));
    }
}
