public class Main {
    public static void main(String[] args) {
        MyArrayList<Integer> arr = new MyArrayList<>();

        arr.add(10);
        arr.add(20);
        arr.add(30);
        arr.addFirst(5);
        arr.addLast(40);
        arr.add(2, 15);

        System.out.println("MyArrayList:");
        printList(arr);

        System.out.println("get(2): " + arr.get(2));
        System.out.println("getFirst(): " + arr.getFirst());
        System.out.println("getLast(): " + arr.getLast());

        arr.set(2, 99);
        System.out.println("After set(2, 99):");
        printList(arr);

        arr.remove(2);
        arr.removeFirst();
        arr.removeLast();
        System.out.println("After removals:");
        printList(arr);

        System.out.println("indexOf(20): " + arr.indexOf(20));
        System.out.println("exists(30): " + arr.exists(30));

        arr.add(7);
        arr.add(2);
        arr.add(50);
        arr.sort();
        System.out.println("After sort:");
        printList(arr);

        System.out.println("size: " + arr.size());





        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.addFirst(5);
        list.addLast(40);
        list.add(2, 15);

        System.out.println("\nMyLinkedList:");
        printList(list);

        System.out.println("get(2): " + list.get(2));
        System.out.println("getFirst(): " + list.getFirst());
        System.out.println("getLast(): " + list.getLast());

        list.set(2, 99);
        System.out.println("After set(2, 99):");
        printList(list);

        list.remove(2);
        list.removeFirst();
        list.removeLast();
        System.out.println("After removals:");
        printList(list);

        System.out.println("indexOf(20): " + list.indexOf(20));
        System.out.println("exists(30): " + list.exists(30));

        list.add(7);
        list.add(2);
        list.add(50);
        list.sort();
        System.out.println("After sort:");
        printList(list);

        System.out.println("size: " + list.size());





        MyStack<Integer> stack = new MyStack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("\nMyStack:");
        System.out.println("peek: " + stack.peek());
        System.out.println("pop: " + stack.pop());
        System.out.println("peek after pop: " + stack.peek());
        System.out.println("size: " + stack.size());

        MyQueue<Integer> queue = new MyQueue<>();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println("\nMyQueue:");
        System.out.println("peek: " + queue.peek());
        System.out.println("dequeue: " + queue.dequeue());
        System.out.println("peek after dequeue: " + queue.peek());
        System.out.println("size: " + queue.size());

        MyMinHeap<Integer> heap = new MyMinHeap<>();
        heap.add(30);
        heap.add(10);
        heap.add(20);
        heap.add(5);

        System.out.println("\nMyMinHeap:");
        System.out.println("peek: " + heap.peek());
        System.out.println("poll: " + heap.poll());
        System.out.println("peek after poll: " + heap.peek());
        System.out.println("size: " + heap.size());

    }

    // Prints all elements of a custom list
    public static <T extends Comparable<T>> void printList(MyList<T> list) {
        for (T item : list) {
            System.out.print(item + " ");
        }
        System.out.println();
    }

}