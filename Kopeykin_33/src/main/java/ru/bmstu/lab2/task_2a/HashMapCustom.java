package ru.bmstu.lab2.task_2a;

/**
 * Хеш-таблица с использованием линейного пробирования.
 *
 * @param <K> тип ключа
 * @param <V> тип значения
 */
public class HashMapCustom<K, V> {
    private static final int DEFAULT_CAPACITY = 16;
    private static final double LOAD_FACTOR = 0.75;
    private static final Object DELETED = new Object();

    private Object[] keys;
    private Object[] values;
    private int size;
    private int capacity;

    /** Инициализирует пустую хеш-таблицу. */
    public HashMapCustom() {
        this.capacity = DEFAULT_CAPACITY;
        this.keys = new Object[capacity];
        this.values = new Object[capacity];
        this.size = 0;
    }

    /** Вставляет или обновляет значение по ключу. */
    public void put(K key, V value) {
        if (key == null) {
            throw new IllegalArgumentException("Null keys are not allowed");
        }
        if (size >= capacity * LOAD_FACTOR) {
            resize();
        }

        int index = getHash(key);
        int firstDeletedIndex = -1;

        while (keys[index] != null) {
            if (keys[index] == DELETED && firstDeletedIndex == -1) {
                firstDeletedIndex = index;
            } else if (keys[index].equals(key)) {
                values[index] = value;
                return;
            }
            index = (index + 1) % capacity;
        }

        if (firstDeletedIndex != -1) {
            index = firstDeletedIndex;
        }

        keys[index] = key;
        values[index] = value;
        size++;
    }

    /** Возвращает значение по ключу либо null. */
    @SuppressWarnings("unchecked")
    public V get(K key) {
        int index = findIndex(key);
        return index != -1 ? (V) values[index] : null;
    }

    /** Проверяет наличие ключа. */
    public boolean containsKey(K key) {
        return findIndex(key) != -1;
    }

    /** Удаляет элемент по ключу. */
    public boolean remove(K key) {
        int index = findIndex(key);
        if (index == -1) {
            return false;
        }
        keys[index] = DELETED;
        values[index] = null;
        size--;
        return true;
    }

    /** Возвращает текущее количество элементов. */
    public int size() {
        return size;
    }

    /** Возвращает текущую емкость таблицы. */
    public int capacity() {
        return capacity;
    }

    private int findIndex(K key) {
        if (key == null) {
            return -1;
        }
        int index = getHash(key);
        while (keys[index] != null) {
            if (keys[index] != DELETED && keys[index].equals(key)) {
                return index;
            }
            index = (index + 1) % capacity;
        }
        return -1;
    }

    private int getHash(K key) {
        // Дополнительный Math.abs страхует от Integer.MIN_VALUE, оставляя логику из условия
        return Math.abs(Math.abs(key.hashCode()) % capacity);
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        int newCapacity = capacity * 2;
        Object[] oldKeys = keys;
        Object[] oldValues = values;

        this.capacity = newCapacity;
        this.keys = new Object[newCapacity];
        this.values = new Object[newCapacity];
        this.size = 0;

        for (int i = 0; i < oldKeys.length; i++) {
            if (oldKeys[i] != null && oldKeys[i] != DELETED) {
                put((K) oldKeys[i], (V) oldValues[i]);
            }
        }
    }
}