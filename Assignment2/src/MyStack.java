// Stack implementation based on MyArrayList
public class MyStack<T extends Comparable<T>> {
    private MyArrayList<T> list;

    // Creates an empty stack
    public MyStack() {
        list = new MyArrayList<>();
    }

    // Adds element to the top of the stack
    public void push(T item) {
        list.addLast(item);
    }

    // Removes and returns top element
    public T pop() {
        T value = list.getLast();
        list.removeLast();
        return value;
    }

    // Returns top element without removing it
    public T peek() {
        return list.getLast();
    }

    public boolean isEmpty() {
        return list.size() == 0;
    }

    // Returns number of elements in stack
    public int size() {
        return list.size();
    }
}