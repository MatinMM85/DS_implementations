public class Queue {
    private Node head;
    private Node tail;
    private int size;
    public void Enqueue(int value) {
        size++;
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
            tail = newNode;
            return;
        }
        tail.setNext(newNode);
        tail = newNode;
    }

    public int Dequeue() {
        if (head == null) {
            System.out.println("Queue is empty");
            return -1;
        }
        size--;
        Node temp = head;
        head = head.getNext();
        if (head == null) {
            tail = null;
        }

        return temp.getData();

    }

    public int getSize(){
        return size;
    }
}
