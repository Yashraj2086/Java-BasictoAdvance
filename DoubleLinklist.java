class Node {
    int data;
    Node prev;
    Node next;

    Node(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}
class DoublyLinkedList {
    Node head;

    DoublyLinkedList() {
        this.head = null;
    }
    public void append(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node last = head;
        while (last.next != null) {
            last = last.next;
        }
        last.next = newNode;
        newNode.prev = last;
    }
    public void displayForward() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = head;
        System.out.println("Forward: ");
        while (current != null) {
            System.out.println(current.data + " <-> ");
            current = current.next;
        }
        System.out.println("null");
    }
    public void displayBackward() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node last = head;
        while (last.next != null) {
            last = last.next;
        }

        System.out.println("Backward: ");
        while (last != null) {
            System.out.println(last.data + " ");
            last = last.prev;
        }
        System.out.println("null");
    }
}
public class DoubleLinklist {
    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();

        list.append(10);
        list.append(20);
        list.append(30);

        list.displayForward();
        list.displayBackward(); 
    }
}
