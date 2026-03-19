package Assignement4;

public class InsertBeginning {

    // Node class inside same file
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static void main(String[] args) {
        Node head = new Node(20);
        head.next = new Node(30);

        // Insert at beginning
        Node newNode = new Node(10);
        newNode.next = head;
        head = newNode;

        // Display
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}