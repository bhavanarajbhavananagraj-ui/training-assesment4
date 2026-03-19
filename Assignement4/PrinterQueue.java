package Assignement4;

    import java.util.LinkedList;
import java.util.Queue;

    public class PrinterQueue {
        public static void main(String[] args) {
            Queue<String> printer = new LinkedList<>();

            // Add print jobs
            printer.add("File1");
            printer.add("File2");
            printer.add("File3");

            // Process jobs
            while (!printer.isEmpty()) {
                System.out.println("Printing: " + printer.poll());
            }
        }
    }

