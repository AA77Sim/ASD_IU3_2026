package ru.university.acsd.lab01;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.params.provider.Arguments.arguments;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;
import java.util.stream.Stream;
import org.junit.jupiter.api.parallel.Isolated;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/** Проверяет ввод, вычисления и вывод всех шести задач. */
@Isolated("Тесты временно заменяют System.in и System.out")
class Lab1Tests {

    @ParameterizedTest(name = "{0}")
    @MethodSource("cases")
    void shouldPrintExpectedResult(String name, Consumer<String[]> task, String input, String expected) {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try (PrintStream captured = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(captured);
            task.accept(new String[0]);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }

        assertEquals(expected, output.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").strip());
    }

    private static Stream<Arguments> cases() {
        return Stream.of(sumCases(), productCases(), squaresCases(), dotProductCases(), prefixCases(), runningCases())
                .flatMap(stream -> stream);
    }

    private static Stream<Arguments> sumCases() {
        return Stream.of(
                example("25: сумма положительных чисел", task_25::main, "5\n1 2 3 4 5", "15"),
                example("25: отрицательное число и ноль", task_25::main, "3\n-7 0 2", "-5"),
                example("25: результат больше int", task_25::main, "2\n2147483647 2147483647", "4294967294"),
                example("25: нет входных данных", task_25::main, "", ""));
    }

    private static Stream<Arguments> productCases() {
        return Stream.of(
                example("26: произведение меньше модуля", task_26::main, "3\n2 3 4", "24"),
                example("26: отрицательное произведение", task_26::main, "2\n-2 3", "1000000001"),
                example("26: произведение из остатков близких к модулю",
                        task_26::main, "2\n1000000006 1000000006", "1"),
                example("26: сокращение большого множителя", task_26::main, "2\n1000000008 5", "5"),
                example("26: множитель кратен модулю", task_26::main, "3\n2 1000000007 -3", "0"),
                example("26: нет входных данных", task_26::main, "", ""));
    }

    private static Stream<Arguments> squaresCases() {
        return Stream.of(
                example("27: сумма квадратов", task_27::main, "3\n1 2 3", "14"),
                example("27: отрицательное число и ноль", task_27::main, "3\n-3 0 2", "13"),
                example("27: квадрат и сумма больше int", task_27::main, "2\n50000 -50000", "5000000000"),
                example("27: нет входных данных", task_27::main, "", ""));
    }

    private static Stream<Arguments> dotProductCases() {
        return Stream.of(
                example("31: два вектора", task_31::main, "3\n1 2 3\n4 5 6", "32"),
                example("31: смешанные знаки и ноль", task_31::main, "3\n-1 0 5\n4 10 -3", "-19"),
                example("31: скалярное произведение больше int", task_31::main, "1\n50000\n50000", "2500000000"),
                example("31: нет входных данных", task_31::main, "", ""));
    }

    private static Stream<Arguments> prefixCases() {
        return Stream.of(
                example("35: несколько запросов", task_35::main, "5\n1 2 3 4 5\n2\n0 2\n1 4", "6\n14"),
                example("35: полный отрезок и крайние элементы", task_35::main,
                        "4\n-2 4 -3 8\n4\n0 3\n0 0\n3 3\n1 2", "7\n-2\n8\n1"),
                example("35: сумма отрезка больше int", task_35::main, "2\n2000000000 2000000000\n1\n0 1",
                        "4000000000"),
                example("35: нет запросов", task_35::main, "1\n5\n0", ""),
                example("35: нет входных данных", task_35::main, "", ""));
    }

    private static Stream<Arguments> runningCases() {
        return Stream.of(
                example("36: бегущая сумма", task_36::main, "4\n1 2 3 4", "1 3 6 10"),
                example("36: сумма убывает и остаётся прежней", task_36::main, "4\n5 -7 0 4", "5 -2 -2 2"),
                example("36: бегущая сумма больше int", task_36::main, "2\n2147483647 1", "2147483647 2147483648"),
                example("36: нет входных данных", task_36::main, "", ""));
    }

    private static Arguments example(String name, Consumer<String[]> task, String input, String expected) {
        return arguments(name, task, input, expected);
    }
}
