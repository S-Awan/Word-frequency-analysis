/*
 * Date: 04/26/2024
 * Name: Shahzaib Awan
 * Class: CS 231
 * Description: This class is an extension of the self-balancing binary search tree
 * implementation. It includes additional methods to rotate nodes and update balance factors.
 * it makes a self-balancing binary search tree.
 * How to run:     java Extension1
 */

import java.util.ArrayList;
import java.util.Comparator;

public class Extension1<K, V> implements MapSet<K, V> {

    /**
     * Node class that stores a key-value pair and references to the left and right
     * children.
     */
    private static class Node<K, V> extends KeyValuePair<K, V> {
        Node<K, V> left;
        Node<K, V> right;
        int balanceFactor;

        public Node(K key, V value) {
            super(key, value);
            left = null;
            right = null;
        }
    }

    private Node<K, V> root;
    private int size;
    private Comparator<K> keyComparator;

    public Extension1() {
        this(null);
    }

    @SuppressWarnings({ "unchecked" })
    public Extension1(Comparator<K> keyComparator) {
        if (keyComparator != null) {
            this.keyComparator = keyComparator;
        } else {
            this.keyComparator = new Comparator<K>() {
                public int compare(K o1, K o2) {
                    return ((Comparable<K>) o1).compareTo(o2);
                }
            };
        }
        size = 0;
        root = null;
    }

    /**
     * Associates the specified value with the specified key in this map. If the map
     * previously contained a mapping for the key, the old value is replaced by the
     * specified value.
     * @param key
     * @param value
     * @return the previous value associated with key, or null if there was no mapping for key.
     */
    public V put(K key, V value) {
        if (size == 0) {
            root = new Node<>(key, value);
            size++;
            return null;
        } else {
            return put(key, value, root);
        }
    }

    /**
     * Private recursive function to put a key-value pair in the self-balancing binary search tree.
     * @param key
     * @param value
     * @param curNode
     * @return
     */
    private V put(K key, V value, Node<K, V> curNode) {
        V oldValue = null;

        if (keyComparator.compare(key, curNode.getKey()) < 0) {
            if (curNode.left == null) {
                curNode.left = new Node<>(key, value);
                size++;

                if (curNode.balanceFactor == 0) {
                    curNode.balanceFactor = -1;
                } else if (curNode.balanceFactor == 1) {
                    curNode.balanceFactor = 0;
                } else if (curNode.left.balanceFactor == -1) {
                    rotateRight(curNode);
                } else if (curNode.left.balanceFactor == 1) {
                    rotateLeftRight(curNode);
                }
            } else {
                oldValue = put(key, value, curNode.left);

                if (curNode.left.balanceFactor == -1) {
                    curNode.balanceFactor--;
                } else if (curNode.left.balanceFactor == 0) {
                    // Do nothing
                } else if (curNode.left.balanceFactor == 1) {
                    curNode.balanceFactor--;
                    rotateLeftRight(curNode);
                }

                if (curNode.balanceFactor == -2) {
                    if (curNode.right != null) {
                        if (curNode.right.balanceFactor == 1) {
                            rotateRightLeft(curNode);
                        } else {
                            rotateRight(curNode);
                        }
                    }
                }
            }
        } else if (keyComparator.compare(key, curNode.getKey()) > 0) {
            if (curNode.right == null) {
                curNode.right = new Node<>(key, value);
                size++;

                if (curNode.balanceFactor == 0) {
                    curNode.balanceFactor = 1;
                } else if (curNode.balanceFactor == -1) {
                    curNode.balanceFactor = 0;
                } else if (curNode.right.balanceFactor == 1) {
                    rotateLeft(curNode);
                } else if (curNode.right.balanceFactor == -1) {
                    rotateRightLeft(curNode);
                }
            } else {
                oldValue = put(key, value, curNode.right);

                if (curNode.right.balanceFactor == 1) {
                    curNode.balanceFactor++;
                } else if (curNode.right.balanceFactor == 0) {
                    // Do nothing
                } else if (curNode.right.balanceFactor == -1) {
                    curNode.balanceFactor++;
                    rotateRightLeft(curNode);
                }

                if (curNode.balanceFactor == 2) {
                    if (curNode.left != null) {
                        if (curNode.left.balanceFactor == -1) {
                            rotateLeftRight(curNode);
                        } else {
                            rotateLeft(curNode);
                        }
                    }
                }
            }
        } else {
            oldValue = curNode.getValue();
            curNode.setValue(value);
        }

        return oldValue;
    }

    /**
     * Rotates the node to the left.
     * @param node
     * @return
     */
    private Node<K, V> rotateLeft(Node<K, V> node) {
        Node<K, V> rightChild = node.right;
        node.right = rightChild.left;
        updateBalanceFactors(node, rightChild);

        return rightChild;
    }

    /**
     * Rotates the node to the right.
     * @param node
     * @return
     */
    private Node<K, V> rotateRight(Node<K, V> node) {
        Node<K, V> leftChild = node.left;
        node.left = leftChild.right;
        updateBalanceFactors(node, leftChild);

        return leftChild;
    }

    /**
     * Rotates the node to the left and then to the right.
     * @param node
     * @return
     */
    private Node<K, V> rotateLeftRight(Node<K, V> node) {
        node.left = rotateLeft(node.left);
        return rotateRight(node);
    }

    /**
     * Rotates the node to the right and then to the left.
     * @param node
     * @return
     */
    private Node<K, V> rotateRightLeft(Node<K, V> node) {
        node.right = rotateRight(node.right);
        return rotateLeft(node);
    }

    /**
     * Updates the balance factors of the node and the rotated node.
     * @param node
     * @param rotatedNode
     */
    private void updateBalanceFactors(Node<K, V> node, Node<K, V> rotatedNode) {
        if (rotatedNode.balanceFactor == 0) {
            node.balanceFactor = 0;
            rotatedNode.balanceFactor = 0;
        } else if (rotatedNode.balanceFactor == 1) {
            node.balanceFactor = -1;
            rotatedNode.balanceFactor = 0;
        } else { // rotatedNode.balanceFactor == -1
            node.balanceFactor = 0;
            rotatedNode.balanceFactor = 1;
        }
    }

    /**
     * Returns true if the self-balancing binary search tree contains the specified key.
     * @param key
     * @return
     */
    public boolean containsKey(K key) {
        V getKey = get(key);
        return getKey != null;
    }

    /**
     * Returns the value to which the specified key is mapped, or null if this map contains no mapping for the key.
     * @param key
     * @return
     */
    public V get(K key) {
        if (size == 0) {
            return null;
        } else {
            return get(key, root);
        }
    }

    /**
     * Private recursive function to get the value associated with a key in the self-balancing binary search tree.
     * @param key
     * @param curNode
     * @return
     */
    private V get(K key, Node<K, V> curNode) {
        if (curNode == null) {
            return null;
        }

        if (keyComparator.compare(key, curNode.getKey()) < 0) {
            return get(key, curNode.left);
        } else if (keyComparator.compare(key, curNode.getKey()) > 0) {
            return get(key, curNode.right);
        } else {
            return curNode.getValue();
        }
    }

    /**
     * Removes the mapping for a key from this map if it is present.
     * @param key
     * @return the previous value associated with key, or null if there was no mapping for key.
     */
    public V remove(K key) {
        if (size == 0) {
            return null;
        }
        return remove(key, root, null);
    }

    /**
     * Private recursive function to remove a key-value pair from the self-balancing binary search tree.
     * @param key
     * @param cur
     * @param parent
     * @return
     */
    private V remove(K key, Node<K, V> cur, Node<K, V> parent) {
        if (cur == null) {
            return null;
        }

        if (keyComparator.compare(key, cur.getKey()) < 0) {
            return remove(key, cur.left, cur);
        } else if (keyComparator.compare(key, cur.getKey()) > 0) {
            return remove(key, cur.right, cur);
        } else {
            size--;
            V removedValue = cur.getValue();

            // Case 1: No children
            if (cur.left == null && cur.right == null) {
                if (parent == null) {
                    root = null;
                } else if (parent.left == cur) {
                    parent.left = null;
                } else {
                    parent.right = null;
                }
            }
            // Case 2: 1 child
            else if (cur.left != null && cur.right == null) {
                if (parent == null) {
                    root = cur.left;
                } else if (parent.left == cur) {
                    parent.left = cur.left;
                } else {
                    parent.right = cur.left;
                }
            } else if (cur.left == null && cur.right != null) {
                if (parent == null) {
                    root = cur.right;
                } else if (parent.right == cur) {
                    parent.right = cur.right;
                } else {
                    parent.left = cur.right;
                }
            }
            // Case 3: 2 children
            else {
                Node<K, V> successorParent = cur;
                Node<K, V> successor = cur.right;

                while (successor.left != null) {
                    successorParent = successor;
                    successor = successor.left;
                }

                if (successorParent != cur) {
                    successorParent.left = successor.right;
                } else {
                    successorParent.right = successor.right;
                }

                successor.right = cur.right;
                successor.left = cur.left;

                if (parent == null) {
                    root = successor;
                } else if (cur == parent.left) {
                    parent.left = successor;
                } else {
                    parent.right = successor;
                }
            }
            return removedValue;
        }
    }

    /**
     * Returns an ArrayList of all the keys in the same order as the values.
     * @return
     */
    public ArrayList<K> keySet() {
        ArrayList<K> keyArray = new ArrayList<>();
        keySet(root, keyArray);
        return keyArray;
    }

    /**
     * Private recursive function to populate the ArrayList with keys.
     * @param cur
     * @param output
     */
    private void keySet(Node<K, V> cur, ArrayList<K> output) {
        if (cur == null) {
            return;
        }
        keySet(cur.left, output);
        output.add(cur.getKey());
        keySet(cur.right, output);
    }

    /**
     * Returns an ArrayList of all the values in the same order as the keys.
     * @return
     */
    public ArrayList<V> values() {
        ArrayList<V> valueArray = new ArrayList<>();
        values(root, valueArray);
        return valueArray;
    }

    /**
     * Private recursive function to populate the ArrayList with values.
     * @param cur
     * @param output
     */
    private void values(Node<K, V> cur, ArrayList<V> output) {
        if (cur == null) {
            return;
        }
        values(cur.left, output);
        output.add(cur.getValue());
        values(cur.right, output);
    }

    /**
     * Returns an ArrayList of all the key-value mappings in the same order as the keys.
     * @return
     */
    public ArrayList<KeyValuePair<K, V>> entrySet() {
        ArrayList<KeyValuePair<K, V>> pairsKeyValue = new ArrayList<>();
        entrySet(root, pairsKeyValue);
        return pairsKeyValue;
    }

    /**
     * Private recursive function to populate the ArrayList with key-value mappings.
     * @param cur
     * @param output
     */
    private void entrySet(Node<K, V> cur, ArrayList<KeyValuePair<K, V>> output) {
        if (cur == null) {
            return;
        }
        entrySet(cur.left, output);
        output.add(cur);
        entrySet(cur.right, output);
    }

    /**
     * Returns the number of key-value mappings in this map.
     * @return
     */
    public int size() {
        return size;
    }

    /**
     * Removes all of the mappings from this map.
     */
    public void clear() {
        root = null;
        size = 0;
    }

    /**
     * Returns the maximum depth of the self-balancing binary search tree.
     * @return
     */
    public int maxDepth() {
        return maxDepth(root);
    }

    /**
     * Private recursive function to calculate the maximum depth of the self-balancing binary search tree.
     * @param cur
     * @return
     */
    private int maxDepth(Node<K, V> cur) {
        if (cur == null) {
            return -1;
        } else {
            int leftDepth = maxDepth(cur.left);
            int rightDepth = maxDepth(cur.right);
            return Math.max(leftDepth, rightDepth) + 1;
        }
    }

    /**
     * Returns the string representation of the self-balancing binary search tree.
     * @return
     */
    public String toString() {
        return toString(root, "root: ", 0);
    }

    /**
     * Private recursive function to create the string representation of the self-balancing binary search tree.
     * @param cur
     * @param direction
     * @param depth
     * @return
     */
    private String toString(Node<K, V> cur, String direction, int depth) {
        String newDirection = "";
        if (cur == null) {
            return "";
        }

        for (int i = 0; i < depth; i++) {
            newDirection += "   ";
        }
        newDirection += direction;

        String right = toString(cur.right, "right: ", depth + 1);
        String left = toString(cur.left, "left: ", depth + 1);

        return right + newDirection + cur.toString() + "\n" + left;
    }

    /**
     * Main method to test the self-balancing binary search tree.
     * @param args
     */
    public static void main(String[] args) {
        // Create a self-balancing BST
        Extension1<Integer, String> bst = new Extension1<>();

        // Insert key-value pairs
        bst.put(3, "Three"); // Adding 3 -> "Three"
        bst.put(2, "Two"); // Adding 2 -> "Two"
        bst.put(1, "One"); // Adding 1 -> "One"
        bst.put(5, "Five"); // Adding 5 -> "Five"
        bst.put(6, "Six"); // Adding 6 -> "Six"

        System.out.println("BST structure after insertion:");
        System.out.println(bst);

        // Retrieve values for specific keys
        System.out.println("\nValue for key 2: " + bst.get(2) + " (Expected: Two)");
        System.out.println("Value for key 5: " + bst.get(5) + " (Expected: Five)");
        System.out.println("Value for key 6: " + bst.get(6) + " (Expected: Six)");

        // Check if keys are present in the BST
        System.out.println("Contains key 1: " + bst.containsKey(1) + " (Expected: true)");
        System.out.println("Contains key 6: " + bst.containsKey(6) + " (Expected: true)");

        // Remove a key-value pair
        System.out.println("Remove key 1: " + bst.remove(1) + " (Expected: One)");

        System.out.println("BST structure after removing key 1:");
        System.out.println(bst);

        // Retrieve the key set, values, and size
        System.out.println("Key Set: " + bst.keySet() + " (Expected: [2, 3, 5, 6])");
        System.out.println("Values: " + bst.values() + " (Expected: [Two, Three, Five, Six])");
        System.out.println("Size: " + bst.size() + " (Expected: 4)");

        // Clear the BST
        bst.clear();

        System.out.println("BST after clearing:");
        System.out.println(bst);
    }

}