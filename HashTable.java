
package citylink;

public class HashTable {

    // Node for separate chaining
    private class Node {
        String key;
        int value;
        Node next;

        Node(String key, int value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    private Node[] table;
    private int size;
    private int collisions;

    public HashTable(int capacity) {
        table = new Node[capacity];
        size = 0;
        collisions = 0;
    }

    // Custom hash function
    private int hashFunction(String key) {

        int hash = 0;

        for (int i = 0; i < key.length(); i++) {
            hash = (hash * 31 + key.charAt(i)) % table.length;
        }

        return Math.abs(hash);
    }

    // Insert a location
    public void insert(String key, int value) {

        int index = hashFunction(key);
        Node current = table[index];

        while (current != null) {

            if (current.key.equalsIgnoreCase(key)) {
                current.value = value;
                return;
            }

            current = current.next;
        }

        if (table[index] != null) {
            collisions++;
        }

        Node newNode = new Node(key, value);
        newNode.next = table[index];
        table[index] = newNode;

        size++;
    }

    // Search for a location
    public int search(String key) {

        int index = hashFunction(key);
        Node current = table[index];

        while (current != null) {

            if (current.key.equalsIgnoreCase(key)) {
                return current.value;
            }

            current = current.next;
        }

        return -1;
    }

    // Delete a location
    public void delete(String key) {

        int index = hashFunction(key);
        Node current = table[index];
        Node previous = null;

        while (current != null) {

            if (current.key.equalsIgnoreCase(key)) {

                if (previous == null) {
                    table[index] = current.next;
                } else {
                    previous.next = current.next;
                }

                size--;
                return;
            }

            previous = current;
            current = current.next;
        }

        System.out.println("Location not found!");
    }

    // Display hash table
    public void display() {

        System.out.println("\n--- LOCATION HASH TABLE ---");

        for (int i = 0; i < table.length; i++) {

            System.out.print("Bucket " + i + ": ");

            Node current = table[i];

            while (current != null) {

                System.out.print("[" + current.key
                        + " = " + current.value + "] -> ");

                current = current.next;
            }

            System.out.println("null");
        }

        System.out.println("Total Locations: " + size);
        System.out.println("Total Collisions: " + collisions);
        System.out.printf("Load Factor: %.2f%n",
                (double) size / table.length);
    }

    public int getSize() {
        return size;
    }
}
