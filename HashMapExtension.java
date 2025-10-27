/*
 * Date: 04/26/2024
 * Name: Shahzaib Awan
 * Class: CS 231
 * Description: This class is an extension of the HashMap class that uses linear probing
 * to handle collisions. It implements the MapSet interface and provides additional
 * functionality for resizing the table and removing elements.
 * How to run:     java HashMapExtension
 */

import java.util.ArrayList;

public class HashMapExtension<K, V> implements MapSet<K, V> {
    private static final int DEFAULT_CAPACITY = 16;
    private static final double LOAD_FACTOR = 0.75;

    private Entry<K, V>[] table;
    private int size;

    public HashMapExtension() {
        this.table = new Entry[DEFAULT_CAPACITY];
        this.size = 0;
    }

    private static class Entry<K, V> {
        K key;
        V value;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private int hash(K key) {
        return Math.abs(key.hashCode() % table.length);
    }

    private void resize() {
        if ((double) size / table.length > LOAD_FACTOR) {
            Entry<K, V>[] oldTable = table;
            table = new Entry[table.length * 2];
            size = 0;

            for (Entry<K, V> entry : oldTable) {
                if (entry != null) {
                    put(entry.key, entry.value);
                }
            }
        }
    }

    @Override
public V put(K key, V value) {
    resize();

    int index = hash(key);
    while (table[index] != null) {
        if (table[index].key.equals(key)) {
            V oldValue = table[index].value;
            table[index].value = value;
            return oldValue;
        }
        index = (index + 1) % table.length;
    }

    table[index] = new Entry<>(key, value);
    size++;
    return null;
}

    @Override
    public V get(K key) {
        int index = hash(key);
        while (table[index] != null) {
            if (table[index].key.equals(key)) {
                return table[index].value;
            }
            index = (index + 1) % table.length;
        }
        return null;
    }

    @Override
    public boolean containsKey(K key) {
        return get(key) != null;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void clear() {
        table = new Entry[DEFAULT_CAPACITY];
        size = 0;
    }

    @Override
    public ArrayList<K> keySet() {
        ArrayList<K> keys = new ArrayList<>();
        for (Entry<K, V> entry : table) {
            if (entry != null) {
                keys.add(entry.key);
            }
        }
        return keys;
    }

    // Implementations for the missing methods
    @Override
    public ArrayList<KeyValuePair<K, V>> entrySet() {
        ArrayList<KeyValuePair<K, V>> entries = new ArrayList<>();
        for (Entry<K, V> entry : table) {
            if (entry != null) {
                entries.add(new KeyValuePair<>(entry.key, entry.value));
            }
        }
        return entries;
    }

    @Override
    public ArrayList<V> values() {
        ArrayList<V> values = new ArrayList<>();
        for (Entry<K, V> entry : table) {
            if (entry != null) {
                values.add(entry.value);
            }
        }
        return values;
    }

    @Override
    public int maxDepth() {
        // Linear probing doesn't involve separate chaining, so this method doesn't apply here.
        // You can return a default value or throw an UnsupportedOperationException.
        throw new UnsupportedOperationException("maxDepth() is not supported for linear probing HashMap.");
    }

    @Override
    public V remove(K key) {
        int index = hash(key);
        while (table[index] != null) {
            if (table[index].key.equals(key)) {
                V removedValue = table[index].value;
                table[index] = null;
                size--;
                return removedValue;
            }
            index = (index + 1) % table.length;
        }
        return null;
    }
}
