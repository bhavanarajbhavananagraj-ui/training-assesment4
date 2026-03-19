package Assignement4;
public class CountNodes {

    // Node class inside main class
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static void main(String[] args) {
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);

        int count = 0;
        Node temp = head;

        // Counting nodes
        while (temp != null) {
            count++;
            temp = temp.next;
        }

        System.out.println("Total nodes: " + count);
    }
}
