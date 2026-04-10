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

    }

    public static <T extends Comparable<T>> void printList(MyList<T> list) {
        for (T item : list) {
            System.out.print(item + " ");
        }
        System.out.println();
    }

}