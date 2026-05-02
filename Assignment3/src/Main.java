// Main class for testing MyHashTable and BST
public class Main {
    public static void main(String[] args) {
        testHashTable();
        testBST();
    }

    // Tests MyHashTable methods
    private static void testHashTable() {
        System.out.println("========== HASH TABLE TEST ==========");

        MyHashTable<MyTestingClass, Student> table = new MyHashTable<>(101);

        MyTestingClass key1 = new MyTestingClass(1, "Aruzhan");
        MyTestingClass key2 = new MyTestingClass(2, "Dias");
        MyTestingClass key3 = new MyTestingClass(3, "Nurali");

        Student student1 = new Student("Aruzhan", 19, 3.5);
        Student student2 = new Student("Dias", 20, 3.2);
        Student student3 = new Student("Nurali", 18, 3.9);

        table.put(key1, student1);
        table.put(key2, student2);
        table.put(key3, student3);

        System.out.println("Size after put: " + table.size());

        System.out.println("Get key2: " + table.get(key2));

        table.put(key2, new Student("Dias Updated", 21, 3.7));
        System.out.println("Get updated key2: " + table.get(key2));

        System.out.println("Contains student1: " + table.contains(student1));
        System.out.println("Key of student1: " + table.getKey(student1));

        System.out.println("Remove key1: " + table.remove(key1));
        System.out.println("Size after remove: " + table.size());

        System.out.println("\nAdding 10000 random elements...");

        MyHashTable<MyTestingClass, Student> bigTable = new MyHashTable<>(101);

        for (int i = 0; i < 10000; i++) {
            int randomId = (int) (Math.random() * 1000000);
            String keyName = "Key" + i;

            MyTestingClass key = new MyTestingClass(randomId, keyName);
            Student student = new Student("Student" + i, 18 + (i % 10), 2.0 + (i % 20) / 10.0);

            bigTable.put(key, student);
        }

        System.out.println("Total size: " + bigTable.size());
        System.out.println("Bucket distribution:");
        bigTable.printBucketSizes();
    }

    // Tests BST methods
    private static void testBST() {
        System.out.println("\n========== BST TEST ==========");

        BST<Integer, String> tree = new BST<>();

        tree.put(50, "A");
        tree.put(30, "B");
        tree.put(70, "C");
        tree.put(20, "D");
        tree.put(40, "E");
        tree.put(60, "F");
        tree.put(80, "G");

        System.out.println("Size after put: " + tree.size());

        System.out.println("Get key 40: " + tree.get(40));
        System.out.println("Get key 70: " + tree.get(70));

        System.out.println("\nIn-order traversal:");
        for (BST.Entry<Integer, String> elem : tree) {
            System.out.println("key is " + elem.getKey() + " and value is " + elem.getValue());
        }

        tree.delete(30);

        System.out.println("\nAfter deleting key 30:");
        System.out.println("Size: " + tree.size());

        for (BST.Entry<Integer, String> elem : tree) {
            System.out.println("key is " + elem.getKey() + " and value is " + elem.getValue());
        }
    }
}