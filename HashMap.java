/*
 * Date: 04/26/2024
 * Name: Shahzaib Awan
 * Class: CS 231
 * Description: This class is an implementation of a HashMap 
 * data structure. It uses an array of Nodes to store key-value pairs.
 * How to run:     java HashMap
 */

import java.lang.reflect.Array;
import java.util.ArrayList;

public class HashMap<K, V> implements MapSet<K, V> {

    /**
     * Node class that stores a key-value pair and a reference to the next node in
     * the list.
     */
    private static class Node<K, V> extends KeyValuePair<K, V> {
        private Node<K, V> next;

        public Node(K k, V v) {
            super(k, v);
            next = null;
        }

    }

    private int size;
    private Node<K, V>[] nodes;
    private double maxLoadFactor;

    /**
     * Default constructor that initializes the HashMap with a capacity of 16.
     */
    public HashMap() {
        this(16);
    }

    /**
     * Constructor that initializes the HashMap with a specified capacity.
     * 
     * @param capacity the initial capacity of the HashMap
     */
    public HashMap(int capacity) {
        this(capacity, 0.75);
    }

    /**
     * Constructor that initializes the HashMap with a specified capacity and load
     * factor.
     * 
     * @param capacity   the initial capacity of the HashMap
     * @param loadFactor the load factor of the HashMap
     */
    public HashMap(int capacity, double loadFactor) {
        this.nodes = (Node<K, V>[]) new Node[capacity];
        this.maxLoadFactor = loadFactor;
        this.size = 0;
    }

    /**
     * Returns the current capacity of the HashMap.
     * 
     * @return the capacity of the HashMap
     */
    public int capacity() {
        return nodes.length;
    }

    /**
     * Returns the hash value of a key.
     * 
     * @param key the key to hash
     * @return the hash value of the key
     */
    public int hash(K key) {
        return Math.abs(key.hashCode() % nodes.length);
    }

    /**
     * Puts a key-value pair into the HashMap. If the key already exists, the value
     * is updated.
     * 
     * @param key   the key to insert
     * @param value the value to insert
     * @return the old value associated with the key, or null if the key did not
     *         exist
     */
    @Override
    public V put(K key, V value) {
        int index = hash(key);
        Node<K, V> node = nodes[index];

        if (node == null) {
            nodes[index] = new Node<K, V>(key, value);
            size++;
            return null;
        }

        if (size + 1 > maxLoadFactor * nodes.length) {
            resize(nodes.length * 2);
            return put(key, value);
        }

        while (node != null && node.next != null) {
            if (node.getKey().equals(key)) {
                V oldValue = node.getValue();
                node.setValue(value);
                return oldValue;
            }
            node = node.next;
        }

        if (node.getKey().equals(key)) {
            V oldValue = node.getValue();
            node.setValue(value);
            return oldValue;
        }

        node.next = new Node<K, V>(key, value);
        size++;

        return null;
    }

    /**
     * Resizes the HashMap to a new capacity.
     * 
     * @param newCapacity the new capacity of the HashMap
     */
    public void resize(int newCapacity) {
        Node<K, V>[] oldNodes = this.nodes;
        this.nodes = (Node<K, V>[]) new Node[newCapacity];
        this.size = 0;

        for (Node<K, V> node : oldNodes) {
            while (node != null) {
                this.put(node.getKey(), node.getValue());
                node = node.next;
            }
        }
    }

    /**
     * Returns the value associated with a key.
     * 
     * @param key the key to search for
     * @return the value associated with the key, or null if the key does not exist
     */
    @Override
    public V get(K key) {
        int index = hash(key);
        Node<K, V> node = nodes[index];
        while (node != null) {
            if (node.getKey().equals(key)) {
                return node.getValue();
            }
            node = node.next;
        }
        return null;
    }

    /**
     * Checks if the HashMap contains a key.
     * 
     * @param key the key to search for
     * @return true if the key exists, false otherwise
     */
    @Override
    public boolean containsKey(K key) {
        return get(key) != null;
    }

    /**
     * Removes a key-value pair from the HashMap.
     * 
     * @param key the key to remove
     * @return the value associated with the key, or null if the key does not exist
     */
    @Override
    public V remove(K key) {
        int index = hash(key);
        Node<K, V> node = nodes[index];
        Node<K, V> prev = null;
        while (node != null) {
            if (node.getKey().equals(key)) {
                if (prev == null) {
                    nodes[index] = node.next;
                } else {
                    prev.next = node.next;
                }
                size--;
                if (size < maxLoadFactor * nodes.length / 4) {
                    resize(nodes.length / 2);
                }
                return node.getValue();
            }
            prev = node;
            node = node.next;
        }
        return null;
    }

    /**
     * Returns the keys in the HashMap.
     * 
     * @return an ArrayList of keys
     */
    @Override
    public ArrayList<K> keySet() {
        ArrayList<K> keys = new ArrayList<K>();
        for (int i = 0; i < this.capacity(); i++) {
            Node<K, V> node = this.nodes[i];
            while (node != null) {
                keys.add((K) node.getKey());
                node = node.next;
            }
        }
        return keys;
    }

    /**
     * Returns the values in the HashMap.
     * 
     * @return an ArrayList of values
     */
    @Override
    public ArrayList<V> values() {
        ArrayList<V> values = new ArrayList<V>();
        for (int i = 0; i < this.capacity(); i++) {
            Node<K, V> node = this.nodes[i];
            while (node != null) {
                values.add((V) node.getValue());
                node = node.next;
            }
        }
        return values;
    }

    /**
     * Returns the key-value pairs in the HashMap.
     * 
     * @return an ArrayList of key-value pairs
     */
    @Override
    public ArrayList<MapSet.KeyValuePair<K, V>> entrySet() {
        ArrayList<MapSet.KeyValuePair<K, V>> entries = new ArrayList<MapSet.KeyValuePair<K, V>>();
        for (int i = 0; i < this.capacity(); i++) {
            Node<K, V> node = this.nodes[i];
            while (node != null) {
                entries.add(new KeyValuePair<K, V>(node.getKey(), node.getValue()));
                node = node.next;
            }
        }
        return entries;
    }

    /**
     * returns the size of the HashMap
     * 
     * @return the size of the HashMap
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * Clears the HashMap.
     */
    @Override
    public void clear() {
        size = 0;
        nodes = (Node<K, V>[]) new Node[16];
    }

    /**
     * Returns the maximum depth of the HashMap.
     * 
     * @return the maximum depth of the HashMap
     */
    @Override
    public int maxDepth() {
        int max = 0;
        for (int i = 0; i < this.capacity(); i++) {
            Node<K, V> node = this.nodes[i];
            int depth = 0;
            while (node != null) {
                depth++;
                node = node.next;
            }
            if (depth > max) {
                max = depth;
            }
        }
        return max;
    }

    /**
     * Returns a string representation of the HashMap.
     * 
     * @return a string representation of the HashMap
     */
    public String toString() {
        String output = "";
        for (int i = 0; i < this.capacity(); i++) {
            Node node = this.nodes[i];
            output += "bin " + i + ": ";
            while (node != null) {
                output += node.toString() + " | ";
                node = node.next;
            }
            output += "\n";
        }
        return output;
    }
}