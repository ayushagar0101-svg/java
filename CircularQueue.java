public class CircularQueue {
    public static void main(String[] args) {

        int q[] = {0, 20, 30, 40, 50, 60, 70, 0};

        int front = 1;
        int rear = 6;
        int size = 8;

        int a[] = {5, 15, 25};

        for (int x : a) {

            if ((rear + 1) % size == front) {
                System.out.println("Queue Overflow: " + x);
            } else {
                rear = (rear + 1) % size;
                q[rear] = x;
                System.out.println("Inserted: " + x);
            }
        }
        System.out.println("Queue elements are: ");
        int i = front;
        while (i != rear) {
            System.out.print(q[i] + " ");
            i = (i + 1) % size;
        }
        System.out.println(q[rear]);
    }
}