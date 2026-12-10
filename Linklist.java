class CustomLinkedList {
    // Node class representing each element
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head; 
    
    public void insert(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        // Otherwise, traverse to the last node
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    
    public void delete(int key) {
        if (head == null) return;

   
        if (head.data == key) {
            head = head.next;
            return;
        }

        Node current = head;
        while (current.next != null && current.next.data != key) {
            current = current.next;
        }


        if (current.next != null) {
            current.next = current.next.next;
        }
    }

    // Print all elements in the list
    public void display() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void Linklist(String[] args) {
        CustomLinkedList list = new CustomLinkedList();

        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insert(40);

        System.out.print("Original List: ");
        list.display(); // Output: 10 -> 20 -> 30 -> 40 -> null

        list.delete(20);
        System.out.print("After deleting 20: ");
        list.display(); // Output: 10 -> 30 -> 40 -> null
    }
}
