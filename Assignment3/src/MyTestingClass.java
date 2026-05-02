// Custom class used as key in MyHashTable
public class MyTestingClass {
    private int id;
    private String name;

    // Constructor for creating custom key objects
    public MyTestingClass(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Returns id
    public int getId() {
        return id;
    }

    // Returns name
    public String getName() {
        return name;
    }

    // Custom hashCode method.
    // It does not use Objects.hash() or any default hashing helper.
    @Override
    public int hashCode() {
        int hash = 17;

        hash = 31 * hash + id;

        int nameHash = 0;
        if (name != null) {
            for (int i = 0; i < name.length(); i++) {
                nameHash = 31 * nameHash + name.charAt(i);
            }
        }

        hash = 31 * hash + nameHash;

        return hash;
    }

    // Checks if two MyTestingClass objects are equal
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof MyTestingClass)) {
            return false;
        }

        MyTestingClass other = (MyTestingClass) obj;

        if (this.id != other.id) {
            return false;
        }

        if (this.name == null) {
            return other.name == null;
        }

        return this.name.equals(other.name);
    }

    // Converts object to readable string
    @Override
    public String toString() {
        return "MyTestingClass{id=" + id + ", name='" + name + "'}";
    }
}