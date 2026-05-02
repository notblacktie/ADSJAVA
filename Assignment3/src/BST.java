import java.util.Iterator;

// Binary Search Tree implementation with key-value pairs
public class BST<K extends Comparable<K>, V> implements Iterable<BST.Entry<K, V>> {

    // Entry is returned during iteration.
    // It allows access to both key and value.
    public static class Entry<K, V> {
        private K key;
        private V value;

        // Constructor for entry
        public Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }

        // Returns key
        public K getKey() {
            return key;
        }

        // Returns value
        public V getValue() {
            return value;
        }
    }

    // Node of the binary search tree
    private class Node {
        private K key;
        private V value;
        private Node left;
        private Node right;

        // Constructor for node
        public Node(K key, V value) {
            this.key = key;
            this.value = value;
            this.left = null;
            this.right = null;
        }
    }

    // Root node of the tree
    private Node root;

    // Number of elements in the tree
    private int size;

    // Creates empty BST
    public BST() {
        root = null;
        size = 0;
    }

    // Inserts new key-value pair or updates value if key already exists
    public void put(K key, V value) {
        root = put(root, key, value);
    }

    // Recursive helper method for insertion
    private Node put(Node node, K key, V value) {
        if (node == null) {
            size++;
            return new Node(key, value);
        }

        int cmp = key.compareTo(node.key);

        if (cmp < 0) {
            node.left = put(node.left, key, value);
        } else if (cmp > 0) {
            node.right = put(node.right, key, value);
        } else {
            node.value = value;
        }

        return node;
    }

    // Returns value by key
    public V get(K key) {
        Node current = root;

        while (current != null) {
            int cmp = key.compareTo(current.key);

            if (cmp < 0) {
                current = current.left;
            } else if (cmp > 0) {
                current = current.right;
            } else {
                return current.value;
            }
        }

        return null;
    }

    // Checks if key exists in the tree
    private boolean containsKey(K key) {
        Node current = root;

        while (current != null) {
            int cmp = key.compareTo(current.key);

            if (cmp < 0) {
                current = current.left;
            } else if (cmp > 0) {
                current = current.right;
            } else {
                return true;
            }
        }

        return false;
    }

    // Deletes node by key
    public void delete(K key) {
        if (containsKey(key)) {
            root = delete(root, key);
            size--;
        }
    }

    // Recursive helper method for deletion
    private Node delete(Node node, K key) {
        if (node == null) {
            return null;
        }

        int cmp = key.compareTo(node.key);

        if (cmp < 0) {
            node.left = delete(node.left, key);
        } else if (cmp > 0) {
            node.right = delete(node.right, key);
        } else {
            if (node.right == null) {
                return node.left;
            }

            if (node.left == null) {
                return node.right;
            }

            Node temp = node;
            node = min(temp.right);
            node.right = deleteMin(temp.right);
            node.left = temp.left;
        }

        return node;
    }

    // Finds node with minimum key
    private Node min(Node node) {
        while (node.left != null) {
            node = node.left;
        }

        return node;
    }

    // Deletes minimum node
    private Node deleteMin(Node node) {
        if (node.left == null) {
            return node.right;
        }

        node.left = deleteMin(node.left);
        return node;
    }

    // Returns number of elements in tree
    public int size() {
        return size;
    }

    // Returns true if tree is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Creates iterator with in-order traversal
    @Override
    public Iterator<Entry<K, V>> iterator() {
        return new Iterator<Entry<K, V>>() {
            private Entry<K, V>[] entries = createEntries();
            private int index = 0;

            @Override
            public boolean hasNext() {
                return index < entries.length;
            }

            @Override
            public Entry<K, V> next() {
                return entries[index++];
            }
        };
    }

    // Creates array of entries in sorted key order
    @SuppressWarnings("unchecked")
    private Entry<K, V>[] createEntries() {
        Entry<K, V>[] entries = new Entry[size];
        int[] index = {0};

        inorder(root, entries, index);

        return entries;
    }

    // In-order traversal: left subtree, root, right subtree
    private void inorder(Node node, Entry<K, V>[] entries, int[] index) {
        if (node == null) {
            return;
        }

        inorder(node.left, entries, index);
        entries[index[0]] = new Entry<>(node.key, node.value);
        index[0]++;
        inorder(node.right, entries, index);
    }
}