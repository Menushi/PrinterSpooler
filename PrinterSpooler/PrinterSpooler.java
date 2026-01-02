public class PrinterSpooler {

    static class Node {
        String job;
        Node next;

        Node(String job) {
            this.job = job;
            this.next = null;
        }
    }

    static class Queue {
        Node front, rear;

        void enqueue(String job) {
            Node newNode = new Node(job);

            if (rear == null) {
                front = rear = newNode;
                return;
            }

            rear.next = newNode;
            rear = newNode;
        }

        void dequeue() {
            if (front == null) {
                System.out.println("Printer queue is empty.");
                return;
            }

            System.out.println("Printing: " + front.job);
            front = front.next;

            if (front == null) {
                rear = null;
            }
        }


        boolean isEmpty() {
            return front == null;
        }
    }

    public static void main(String[] args) {

        Queue printerQueue = new Queue();
        
        printerQueue.enqueue("Document1.pdf");
        printerQueue.enqueue("Image.png");
        printerQueue.enqueue("Report.docx");


        while (!printerQueue.isEmpty()) {
            printerQueue.dequeue();
        }
    }
}
