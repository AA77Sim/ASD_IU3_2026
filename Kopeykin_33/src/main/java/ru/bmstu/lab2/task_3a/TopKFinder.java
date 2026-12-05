package ru.bmstu.lab2.task_3a;

import ru.bmstu.lab2.task_1a.PriorityQueueCustom;

import java.util.ArrayList;
import java.util.List;

/** Утилитный класс для работы с алгоритмом Top-K. */
public class TopKFinder {

    /**
     * Находит K наибольших элементов списка за O(n log k).
     *
     * @param input исходный список элементов
     * @param k количество элементов для поиска
     * @param <T> тип, реализующий Comparable
     * @return список из K наибольших элементов
     */
    public static <T extends Comparable<T>> List<T> topK(List<T> input, int k) {
        if (k <= 0) {
            return new ArrayList<>();
        }

        PriorityQueueCustom<T> minHeap = new PriorityQueueCustom<>();

        for (T item : input) {
            if (minHeap.size() < k) {
                minHeap.add(item);
            } else if (item.compareTo(minHeap.peek()) > 0) {
                minHeap.poll();
                minHeap.add(item);
            }
        }

        List<T> result = new ArrayList<>(minHeap.size());
        while (!minHeap.isEmpty()) {
            result.add(minHeap.poll());
        }

        return result;
    }
}