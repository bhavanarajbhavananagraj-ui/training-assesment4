package Assignement4;

    public class StackArray {
        int[] stack = new int[5];
        int top = -1;

        void push(int data) {
            if (top == stack.length - 1) {
                System.out.println("Stack Overflow");
            } else {
                stack[++top] = data;
            }
        }

        void pop() {
            if (top == -1) {
                System.out.println("Stack Underflow");
            } else {
                System.out.println("Deleted: " + stack[top--]);
            }
        }

        void display() {
            for (int i = top; i >= 0; i--) {
                System.out.print(stack[i] + " ");
            }
        }

        public static void main(String[] args) {
            StackArray s = new StackArray();
            s.push(10);
            s.push(20);
            s.push(30);
            s.display();
        }
    }

