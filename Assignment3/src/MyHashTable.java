public class MyHashTable<K, V> {

    private class HashNode<K, V> {
        private K key;
        private V value;
        private HashNode<K, V> next;

        public HashNode(K key, V value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }

        @Override
        public String toString() {
            return "{" + key + " " + value + "}";
        }
    }

    private HashNode<K, V>[] chainArray;

    private int M = 11;

    private int size;

    @SuppressWarnings("unchecked")
    public MyHashTable() {
        chainArray = new HashNode[M];
        size = 0;
    }

    @SuppressWarnings("unchecked")
    public MyHashTable(int M) {
        if (M <= 0) {
            throw new RuntimeException("Number of buckets must be positive");
        }

        this.M = M;
        chainArray = new HashNode[M];
        size = 0;
    }

    private int hash(K key) {
        if (key == null) {
            return 0;
        }

        return (key.hashCode() & 0x7fffffff) % M;
    }

    private boolean isEqual(Object a, Object b) {
        if (a == null) {
            return b == null;
        }

        return a.equals(b);
    }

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

    public int size() {
        return size;
    }

    public int bucketCount() {
        return M;
    }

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

    public void printBucketSizes() {
        for (int i = 0; i < M; i++) {
            System.out.println("Bucket " + i + ": " + bucketSize(i) + " elements");
        }
    }
}