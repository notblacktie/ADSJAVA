// Queue implementation based on MyLinkedList
public class MyQueue<T extends Comparable<T>> {
    private MyLinkedList<T> list;

    // Creates an empty queue
    public MyQueue() {
        list = new MyLinkedList<>();
    }

    // Adds element to the end of the queue
    public void enqueue(T item) {
        list.addLast(item);
    }

    // Removes and returns front element
    public T dequeue() {
        T value = list.getFirst();
        list.removeFirst();
        return value;
    }

    // Returns front element without removing it
    public T peek() {
        return list.getFirst();
    }

    public boolean isEmpty() {
        return list.size() == 0;
    }

    public int size() {
        return list.size();
    }
}