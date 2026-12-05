package ru.bmstu.lab01;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Isolated;
import ru.bmstu.lab01.task_1.Task1;
import ru.bmstu.lab01.task_2.Task2;
import ru.bmstu.lab01.task_3.Task3;
import ru.bmstu.lab01.task_5.Task5;
import ru.bmstu.lab01.task_9.Task9;
import ru.bmstu.lab01.task_25.Task25;
import ru.bmstu.lab01.task_26.Task26;
import ru.bmstu.lab01.task_27.Task27;
import ru.bmstu.lab01.task_31.Task31;
import ru.bmstu.lab01.task_36.Task36;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Isolated
class TaskConsoleTest {

    @Test
    void shouldPrintExtremeValuesInMinMaxOrder() {
        String output = runTask("2\n2147483647 -2147483648\n", () -> Task1.main(new String[0]));
        assertEquals("-2147483648 2147483647" + System.lineSeparator(), output);
    }

    @Test
    void shouldPrintIndexWhenValueIsAtTheEnd() {
        String output = runTask("4\n8 -2 4 -6\n-6\n", () -> Task2.main(new String[0]));
        assertEquals("3" + System.lineSeparator(), output);
    }

    @Test
    void shouldCountNegativeValuesAtBothEnds() {
        String output = runTask("4\n-2 5 0 -2\n-2\n", () -> Task3.main(new String[0]));
        assertEquals("2" + System.lineSeparator(), output);
    }

    @Test
    void shouldPrintEvenIndexSumLargerThanIntMaximum() {
        String input = "4\n2000000000 17 2000000000 23\n";
        String output = runTask(input, () -> Task5.main(new String[0]));
        assertEquals("4000000000" + System.lineSeparator(), output);
    }

    @Test
    void shouldPrintYesForEqualNegativeValues() {
        String output = runTask("2\n-3 -3\n", () -> Task9.main(new String[0]));
        assertEquals("YES" + System.lineSeparator(), output);
    }

    @Test
    void shouldPrintNoWhenOnlyTheLastPairIsOutOfOrder() {
        String output = runTask("4\n1 2 5 4\n", () -> Task9.main(new String[0]));
        assertEquals("NO" + System.lineSeparator(), output);
    }

    @Test
    void shouldPrintSumSmallerThanIntMinimum() {
        String output = runTask("2\n-2000000000 -2000000000\n", () -> Task25.main(new String[0]));
        assertEquals("-4000000000" + System.lineSeparator(), output);
    }

    @Test
    void shouldReduceLargeProductByModulus() {
        String output = runTask("2\n100000 100000\n", () -> Task26.main(new String[0]));
        assertEquals("999999937" + System.lineSeparator(), output);
    }

    @Test
    void shouldPrintLargeSumOfSquares() {
        String output = runTask("2\n50000 -50000\n", () -> Task27.main(new String[0]));
        assertEquals("5000000000" + System.lineSeparator(), output);
    }

    @Test
    void shouldPrintSumOfSquaresAboveLongMaximum() {
        String input = "3\n2000000000 2000000000 2000000000\n";
        String output = runTask(input, () -> Task27.main(new String[0]));
        assertEquals("12000000000000000000" + System.lineSeparator(), output);
    }

    @Test
    void shouldReadBothArraysAndPrintLargeScalarProduct() {
        String input = "2\n50000 -60000\n50000 -10000\n";
        String output = runTask(input, () -> Task31.main(new String[0]));
        assertEquals("3100000000" + System.lineSeparator(), output);
    }

    @Test
    void shouldPrintScalarProductAboveLongMaximum() {
        String input = "2\n-2147483648 -2147483648\n-2147483648 -2147483648\n";
        String output = runTask(input, () -> Task31.main(new String[0]));
        assertEquals("9223372036854775808" + System.lineSeparator(), output);
    }

    @Test
    void shouldPrintEachRunningSumSeparatedByOneSpace() {
        String input = "3\n2000000000 2000000000 -2000000000\n";
        String output = runTask(input, () -> Task36.main(new String[0]));
        assertEquals("2000000000 4000000000 2000000000" + System.lineSeparator(), output);
    }

    private String runTask(String input, Runnable task) {
        InputStream originalInput = System.in;
        PrintStream originalOutput = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try (PrintStream testOutput = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(testOutput);
            task.run();
        } finally {
            System.setIn(originalInput);
            System.setOut(originalOutput);
        }

        return output.toString(StandardCharsets.UTF_8);
    }
}
