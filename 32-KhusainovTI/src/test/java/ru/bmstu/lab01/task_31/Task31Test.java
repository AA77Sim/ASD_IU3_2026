package ru.bmstu.lab01.task_31;

import java.math.BigInteger;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Task31Test {

    @Test
    void shouldCalculateScalarProduct() {
        int[] firstNumbers = {1, 2, 3};
        int[] secondNumbers = {4, 5, 6};
        BigInteger actualResult = Task31.calculateScalarProduct(firstNumbers, secondNumbers);
        assertEquals(BigInteger.valueOf(32), actualResult);
    }

    @Test
    void shouldWorkWithNegativeNumbers() {
        int[] firstNumbers = {-1, 2};
        int[] secondNumbers = {3, -4};
        BigInteger actualResult = Task31.calculateScalarProduct(firstNumbers, secondNumbers);
        assertEquals(BigInteger.valueOf(-11), actualResult);
    }

    @Test
    void shouldReturnZeroForZeroArray() {
        int[] firstNumbers = {0, 0, 0};
        int[] secondNumbers = {4, 5, 6};
        BigInteger actualResult = Task31.calculateScalarProduct(firstNumbers, secondNumbers);
        assertEquals(BigInteger.ZERO, actualResult);
    }

    @Test
    void shouldCalculateScalarProductBelowLongMinimum() {
        int[] firstNumbers = {Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE};
        int[] secondNumbers = {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE};
        BigInteger expected = new BigInteger("-13835058048839712768");
        assertEquals(expected, Task31.calculateScalarProduct(firstNumbers, secondNumbers));
    }
}
