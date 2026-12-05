package ru.bmstu.lab2.task_1a;

import java.util.Arrays;
import java.util.NoSuchElementException;

/**
 * Очередь с приоритетом (min-heap) на динамическом массиве.
 * Извлечение элементов происходит в порядке неубывания.
 *
 * @param <T> тип элементов, реализующий Comparable
 */
public class PriorityQueueCustom<T extends Comparable<T>> {
    private static final int DEFAULT_CAPACITY = 10;
    private Object[] elements;
    private int size;

    /** Инициализирует пустую очередь. */
    public PriorityQueueCustom() {
        this.elements = new Object[DEFAULT_CAPACITY];
        this.size = 0;
    }

    /**
     * Добавляет элемент в очередь.
     * Асимптотика: O(log n).
     *
     * @param item элемент для добавления
     */
    public void add(T item) {
        if (size == elements.length) {
            elements = Arrays.copyOf(elements, elements.length * 2);
        }
        elements[size] = item;
        siftUp(size);
        size++;
    }

    /**
     * Извлекает и возвращает минимальный элемент.
     * Асимптотика: O(log n).
     *
     * @return минимальный элемент
     * @throws NoSuchElementException если очередь пуста
     */
    @SuppressWarnings("unchecked")
    public T poll() {
        if (isEmpty()) {
            throw new NoSuchElementException("Priority queue is empty");
        }
        T result = (T) elements[0];
        size--;
        elements[0] = elements[size];
        elements[size] = null;
        if (size > 0) {
            siftDown(0);
        }
        return result;
    }

    /**
     * Возвращает минимальный элемент без удаления.
     * Асимптотика: O(1).
     *
     * @return минимальный элемент
     * @throws NoSuchElementException если очередь пуста
     */
    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Priority queue is empty");
        }
        return (T) elements[0];
    }

    /** Возвращает количество элементов в очереди. */
    public int size() {
        return size;
    }

    /** Проверяет, пуста ли очередь. */
    public boolean isEmpty() {
        return size == 0;
    }

    @SuppressWarnings("unchecked")
    private void siftUp(int index) {
        while (index > 0) {
            int parentIndex = (index - 1) / 2;
            T current = (T) elements[index];
            T parent = (T) elements[parentIndex];
            if (current.compareTo(parent) >= 0) {
                break;
            }
            swap(index, parentIndex);
            index = parentIndex;
        }
    }

    @SuppressWarnings("unchecked")
    private void siftDown(int index) {
        while (2 * index + 1 < size) {
            int leftChildIndex = 2 * index + 1;
            int rightChildIndex = 2 * index + 2;
            int minIndex = leftChildIndex;

            if (rightChildIndex < size) {
                T leftChild = (T) elements[leftChildIndex];
                T rightChild = (T) elements[rightChildIndex];
                if (rightChild.compareTo(leftChild) < 0) {
                    minIndex = rightChildIndex;
                }
            }

            T current = (T) elements[index];
            T minChild = (T) elements[minIndex];
            if (current.compareTo(minChild) <= 0) {
                break;
            }
            swap(index, minIndex);
            index = minIndex;
        }
    }

    private void swap(int i, int j) {
        Object temp = elements[i];
        elements[i] = elements[j];
        elements[j] = temp;
    }
}