/*
 * Date: 04/26/2024
 * Name: Shahzaib Awan
 * Class: CS 231
 * Description: This class is a binary
 * search tree implementation of the MapSet
 * interface. It uses a Node class to store
 * key-value pairs and a Comparator to compare
 * keys. 
 * how to use the class: java BSTMapTester
 */
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Comparator;

public class BSTMap<K, V> implements MapSet<K, V> {

    private static class Node<K, V> extends KeyValuePair<K, V> {

        private Node<K, V> leftChild;
        private Node<K, V> rightChild;

        public Node(K k, V v) {
            super(k, v);
        }
    }

    private Node<K, V> root;
    private int size;
    private Comparator<K> comparator;

    /**
     * Constructor for BSTMap
     * @param comparator
     */
    public BSTMap(Comparator<K> comparator) {
        if (comparator != null) {
            this.comparator = comparator;
        } else {
            this.comparator = new Comparator<K>() {
                @Override
                public int compare(K o1, K o2) {
                    return ((Comparable<K>) o1).compareTo(o2);
                }
            };
        }
    }

    /**
     * Constructor for BSTMap
     */
    public BSTMap() {
        this(null);
    }

    /**
     * Puts a key-value pair into the map
     * @param key
     * @param value
     * @return the old value if the key already exists, null otherwise
     */
    @Override
    public V put(K key, V value) {
        if (root == null) {
            root = new Node<>(key, value);
            size++;
            return null;
        } else {
            V oldValue = put(key, value, root);
            if (oldValue == null) {
                size++;
            }
            return oldValue;
        }
    }

    /**
     * Helper method for put
     * @param key
     * @param value
     * @param cur
     * @return the old value if the key already exists, null otherwise
     */
    private V put(K key, V value, Node<K, V> cur) {
        if (comparator.compare(key, cur.getKey()) < 0) {
            if (cur.leftChild != null) {
                return put(key, value, cur.leftChild);
            } else {
                cur.leftChild = new Node<>(key, value);
                return null;
            }
        } else if (comparator.compare(key, cur.getKey()) > 0) {
            if (cur.rightChild != null) {
                return put(key, value, cur.rightChild);
            } else {
                cur.rightChild = new Node<>(key, value);
                return null;
            }
        } else { // in this case, cur.getKey() == key
            V oldValue = cur.getValue();
            cur.setValue(value);
            return oldValue;
        }
    }

    /**
     * Checks if the map contains a key
     * @param key
     * @return true if the key exists, false otherwise
     */
    @Override
    public boolean containsKey(K key) {
        // return containsKey(key, root);
        return get(key) != null;
    }

    // private boolean containsKey(K key, Node<K, V> cur) {
    // if (cur == null) {
    // return false;
    // } else if (comparator.compare(key, cur.getKey()) < 0) {
    // return containsKey(key, cur.leftChild);
    // } else if (comparator.compare(key, cur.getKey()) > 0) {
    // return containsKey(key, cur.rightChild);
    // } else {
    // return true;
    // }
    // }

    /**
     * Gets the value of a key
     * @param key
     * @return the value of the key, null if the key does not exist
     */
    @Override
    public V get(K key) {
        return get(key, root);
    }

    /**
     * Helper method for get
     * @param key
     * @param cur
     * @return the value of the key, null if the key does not exist
     */
    private V get(K key, Node<K, V> cur) {
        if (cur == null) {
            return null;
        } else if (comparator.compare(key, cur.getKey()) < 0) {
            return get(key, cur.leftChild);
        } else if (comparator.compare(key, cur.getKey()) > 0) {
            return get(key, cur.rightChild);
        } else {
            return cur.getValue();
        }
    }

    /**
     * Removes a key-value pair from the map
     * @param key
     * @return the value of the key, null if the key does not exist
     */
    @Override
    public V remove(K key) {
        Node<K, V> current = root;
        Node<K, V> parent = null;

        while (current != null && !current.getKey().equals(key)) {
            parent = current;
            if (comparator.compare(key, current.getKey()) < 0) {
                current = current.leftChild;
            } else {
                current = current.rightChild;
            }
        }

        V oldValue = null;
        if (current != null) {
            oldValue = current.getValue();
            handleReplacement(current, parent);
            size--;
        }
        return oldValue;
    }

    /**
     * Helper method for remove
     * @param toDelete
     * @param parent
     */
    private void handleReplacement(Node<K, V> toDelete, Node<K, V> parent) {
        if (toDelete.leftChild == null && toDelete.rightChild == null) {
            if (parent == null) {
                root = null;
            } else if (parent.leftChild == toDelete) {
                parent.leftChild = null;
            } else {
                parent.rightChild = null;
            }
        }

        else if (toDelete.leftChild == null || toDelete.rightChild == null) {
            Node<K, V> child = (toDelete.leftChild != null) ? toDelete.leftChild : toDelete.rightChild;
            if (parent == null) {
                root = child;
            } else if (parent.leftChild == toDelete) {
                parent.leftChild = child;
            } else {
                parent.rightChild = child;
            }
        }

        else {
            Node<K, V> successorParent = toDelete;
            Node<K, V> successor = toDelete.leftChild;
            while (successor.rightChild != null) {
                successorParent = successor;
                successor = successor.rightChild;
            }

            if (parent == null) {
                root = successor;
            } else if (parent.leftChild == toDelete) {
                parent.leftChild = successor;
            } else {
                parent.rightChild = successor;
            }

            if (successorParent != toDelete) {
                successorParent.rightChild = successor.leftChild;
                successor.leftChild = toDelete.leftChild;
            }
            successor.rightChild = toDelete.rightChild;
        }
    }

    /**
     * Returns the key set of the map
     * @return an ArrayList of keys
     */
    @Override
    public ArrayList<K> keySet() {
        ArrayList<K> output = new ArrayList<>();
        keySet(root, output);
        return output;
    }

    /**
     * Helper method for keySet
     * @param cur
     * @param output
     */
    private void keySet(Node<K, V> cur, ArrayList<K> output) {
        if (cur == null) {
            return;
        }
        keySet(cur.leftChild, output);
        output.add(cur.getKey());
        keySet(cur.rightChild, output);
    }

    /**
     * Returns the value set of the map
     * @return an ArrayList of values
     */
    @Override
    public ArrayList<V> values() {
        ArrayList<V> output = new ArrayList<>();
        values(root, output);
        return output;
    }

    /**
     * Helper method for values
     * @param cur
     * @param output
     */
    private void values(Node<K, V> cur, ArrayList<V> output) {
        if (cur == null) {
            return;
        }
        values(cur.leftChild, output);
        output.add(cur.getValue());
        values(cur.rightChild, output);
    }

    /**
     * Returns the entry set of the map
     * @return an ArrayList of key-value pairs
     */
    @Override
    public ArrayList<KeyValuePair<K, V>> entrySet() {
        ArrayList<KeyValuePair<K, V>> output = new ArrayList<>();
        entrySet(root, output);
        return output;
    }

    /**
     * Helper method for entrySet
     * @param cur
     * @param output
     */
    private void entrySet(Node<K, V> cur, ArrayList<KeyValuePair<K, V>> output) {
        if (cur == null) {
            return;
        }
        entrySet(cur.leftChild, output);
        output.add(cur);
        entrySet(cur.rightChild, output);
    }

    /**
     * Returns the size of the map
     * @return the size of the map
     */
    @Override
    public int size() {
        return this.size;
    }

    /**
     * Checks if the map is empty
     * @return true if the map is empty, false otherwise
     */
    @Override
    public void clear() {
        size = 0;
        root = null;
    }

    /**
     * Returns the maximum depth of the map
     * @return the maximum depth of the map
     */
    @Override
    public int maxDepth() {
        return maxDepth(root);
    }

    /**
     * Helper method for maxDepth
     * @param cur
     * @return the maximum depth of the map
     */
    private int maxDepth(Node<K, V> cur) {
        if (cur == null) {
            return 0;
        } else {
            return 1 + Math.max(maxDepth(cur.leftChild), maxDepth(cur.rightChild));
        }
    }

    /**
     * To string method for the map
     * @param cur
     * @param curDepth
     * @return
     */
    private String toString(Node cur, int curDepth) {
        if (cur == null) {
            return "";
        } else { // Ordering of these call matters for it to be sorted
            String output = this.toString(cur.leftChild, curDepth + 1);
            output += "\t".repeat(curDepth) + cur.toString() + "\n";
            output += this.toString(cur.rightChild, curDepth + 1);
            return output;
        }
    }

    /**
     * To string method for the map
     * @return
     */
    public String toString() {
        return this.toString(this.root, 0);
    }

}
