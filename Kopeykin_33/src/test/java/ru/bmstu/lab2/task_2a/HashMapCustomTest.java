package ru.bmstu.lab2.task_2a;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class HashMapCustomTest {

    private HashMapCustom<String, Integer> map;

    @BeforeEach
    void setUp() {
        map = new HashMapCustom<>();
    }

    @Test
    void shouldReturnSizeZeroWhenMapIsCreated() {
        Assertions.assertEquals(0, map.size());
    }

    @Test
    void shouldThrowExceptionWhenKeyIsNullOnPut() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> map.put(null, 1));
    }

    @Test
    void shouldPutAndGetSingleElement() {
        map.put("key1", 100);
        Assertions.assertEquals(100, map.get("key1"));
    }

    @Test
    void shouldReturnNullWhenKeyDoesNotExist() {
        Assertions.assertNull(map.get("nonexistent"));
    }

    @Test
    void shouldUpdateValueWhenKeyAlreadyExists() {
        map.put("key1", 100);
        map.put("key1", 200);
        Assertions.assertEquals(200, map.get("key1"));
        Assertions.assertEquals(1, map.size());
    }

    @Test
    void shouldReturnTrueWhenKeyExists() {
        map.put("test", 1);
        Assertions.assertTrue(map.containsKey("test"));
    }

    @Test
    void shouldReturnFalseWhenKeyIsRemoved() {
        map.put("test", 1);
        map.remove("test");
        Assertions.assertFalse(map.containsKey("test"));
    }

    @Test
    void shouldDecreaseSizeWhenElementIsRemoved() {
        map.put("test", 1);
        map.remove("test");
        Assertions.assertEquals(0, map.size());
    }

    @Test
    void shouldHandleLinearProbingCollisionCorrectly() {
        // Создаем ключи с одинаковыми хешами (в искусственной ситуации)
        // Здесь мы просто вставляем множество элементов, провоцируя коллизии и ресайз
        for (int i = 0; i < 20; i++) {
            map.put("key" + i, i);
        }
        Assertions.assertEquals(20, map.size());
        Assertions.assertEquals(19, map.get("key19"));
    }

    @Test
    void shouldRehashWhenLoadFactorExceeded() {
        int initialCapacity = map.capacity();
        for (int i = 0; i < 15; i++) {
            map.put("k" + i, i);
        }
        Assertions.assertTrue(map.capacity() > initialCapacity);
    }
}