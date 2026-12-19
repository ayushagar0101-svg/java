public class Circular {
    

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static boolean isCircular(Node head) {

        if(head == null)
            return false;

        Node temp = head.next;

        while(temp != null && temp != head) {
            temp = temp.next;
        }

        return temp == head;
    }

    public static void main(String[] args) {

        Node first = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);

        first.next = second;
        second.next = third;
        third.next = first;

        if(isCircular(first))
            System.out.println("Circular Linked List");
        else
            System.out.println("Not Circular Linked List");
    }

}
