// Custom hash table implementation using separate chaining
public class MyHashTable<K, V> {

    // Node for storing key-value pair inside a chain
    private class HashNode<K, V> {
        private K key;
        private V value;
        private HashNode<K, V> next;

        // Constructor for hash node
        public HashNode(K key, V value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }

        // Converts node to readable string
        @Override
        public String toString() {
            return "{" + key + " " + value + "}";
        }
    }

    // Array of chains
    private HashNode<K, V>[] chainArray;

    // Number of buckets
    private int M = 11;

    // Number of key-value pairs
    private int size;

    // Default constructor with 11 buckets
    @SuppressWarnings("unchecked")
    public MyHashTable() {
        chainArray = new HashNode[M];
        size = 0;
    }

    // Constructor with custom number of buckets
    @SuppressWarnings("unchecked")
    public MyHashTable(int M) {
        if (M <= 0) {
            throw new RuntimeException("Number of buckets must be positive");
        }

        this.M = M;
        chainArray = new HashNode[M];
        size = 0;
    }

    // Converts key hashCode to bucket index
    private int hash(K key) {
        if (key == null) {
            return 0;
        }

        return (key.hashCode() & 0x7fffffff) % M;
    }

    // Compares two objects safely
    private boolean isEqual(Object a, Object b) {
        if (a == null) {
            return b == null;
        }

        return a.equals(b);
    }

    // Adds new key-value pair or updates value if key already exists
    public void put(K key, V value) {
        int index = hash(key);

        HashNode<K, V> current = chainArray[index];

        while (current != null) {
            if (isEqual(current.key, key)) {
                current.value = value;
                return;
            }
            current = current.next;
        }

        HashNode<K, V> newNode = new HashNode<>(key, value);
        newNode.next = chainArray[index];
        chainArray[index] = newNode;
        size++;
    }

    // Returns value by key
    public V get(K key) {
        int index = hash(key);

        HashNode<K, V> current = chainArray[index];

        while (current != null) {
            if (isEqual(current.key, key)) {
                return current.value;
            }
            current = current.next;
        }

        return null;
    }

    // Removes key-value pair by key and returns removed value
    public V remove(K key) {
        int index = hash(key);

        HashNode<K, V> current = chainArray[index];
        HashNode<K, V> previous = null;

        while (current != null) {
            if (isEqual(current.key, key)) {
                if (previous == null) {
                    chainArray[index] = current.next;
                } else {
                    previous.next = current.next;
                }

                size--;
                return current.value;
            }

            previous = current;
            current = current.next;
        }

        return null;
    }

    // Checks if value exists in the hash table
    public boolean contains(V value) {
        for (int i = 0; i < M; i++) {
            HashNode<K, V> current = chainArray[i];

            while (current != null) {
                if (isEqual(current.value, value)) {
                    return true;
                }
                current = current.next;
            }
        }

        return false;
    }

    // Returns key by value
    public K getKey(V value) {
        for (int i = 0; i < M; i++) {
            HashNode<K, V> current = chainArray[i];

            while (current != null) {
                if (isEqual(current.value, value)) {
                    return current.key;
                }
                current = current.next;
            }
        }

        return null;
    }

    // Returns number of elements
    public int size() {
        return size;
    }

    // Returns number of buckets
    public int bucketCount() {
        return M;
    }

    // Returns number of elements in one bucket
    public int bucketSize(int index) {
        if (index < 0 || index >= M) {
            throw new RuntimeException("Invalid bucket index");
        }

        int count = 0;
        HashNode<K, V> current = chainArray[index];

        while (current != null) {
            count++;
            current = current.next;
        }

        return count;
    }

    // Prints number of elements in every bucket
    public void printBucketSizes() {
        for (int i = 0; i < M; i++) {
            System.out.println("Bucket " + i + ": " + bucketSize(i) + " elements");
        }
    }
}