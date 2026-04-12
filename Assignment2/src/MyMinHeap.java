// Min-heap implementation based on MyArrayList
public class MyMinHeap<T extends Comparable<T>> {
    private MyArrayList<T> heap;

    // Creates an empty min-heap
    public MyMinHeap() {
        heap = new MyArrayList<>();
    }

    // Adds element and restores heap property
    public void add(T item) {
        heap.addLast(item);
        siftUp(heap.size() - 1);
    }

    // Returns minimum element
    public T peek() {
        if (heap.size() == 0) {
            throw new RuntimeException("Heap is empty");
        }
        return heap.get(0);
    }

    // Removes and returns minimum element
    public T poll() {
        if (heap.size() == 0) {
            throw new RuntimeException("Heap is empty");
        }

        T min = heap.get(0);
        T last = heap.get(heap.size() - 1);

        heap.set(0, last);
        heap.removeLast();

        if (heap.size() > 0) {
            siftDown(0);
        }

        return min;
    }

    public int size() {
        return heap.size();
    }

    public boolean isEmpty() {
        return heap.size() == 0;
    }

    // Moves element up until heap property is restored
    private void siftUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;

            if (heap.get(index).compareTo(heap.get(parent)) < 0) {
                swap(index, parent);
                index = parent;
            } else {
                break;
            }
        }
    }

    // Moves element down until heap property is restored
    private void siftDown(int index) {
        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int smallest = index;

            if (left < heap.size() && heap.get(left).compareTo(heap.get(smallest)) < 0) {
                smallest = left;
            }

            if (right < heap.size() && heap.get(right).compareTo(heap.get(smallest)) < 0) {
                smallest = right;
            }

            if (smallest != index) {
                swap(index, smallest);
                index = smallest;
            } else {
                break;
            }
        }
    }

    // Swaps two elements in the heap
    private void swap(int i, int j) {
        T temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }
}