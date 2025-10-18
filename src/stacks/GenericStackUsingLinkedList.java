package stacks;


import java.util.NoSuchElementException;

class Node<T> {
    public T data;
    public Node<T> next;

    public Node(T data) {
        this.data = data;
        this.next = null;
    }

}

class LinkedList <T> {

    private Node<T> head;
    private int size;

    public LinkedList() {
        this.head = null;
        this.size = 0;
    }


    public void pushAtEnd(T data) {

        // create a new Node
        Node <T> newNode = new Node<>(data);

        if (this.head == null) {
            head = newNode;
            size++;
            return;
        }

        Node<T> ptr = this.head;

        while (ptr.next != null) {
            ptr = ptr.next;
        }
        ptr.next = newNode;
        size++;

    }


    public T deleteAtEnd() {

        // empty linked list
        if (this.head == null) {
            return null;
        }


        // if only one node
        if (this.head.next == null) {

            T data = this.head.data;
            size--;
            this.head = null;

            return data;
        }

        Node<T> ptr = this.head;
        Node<T> prv = null ;
        while (ptr.next != null) {
            prv = ptr;
            ptr = ptr.next;
        }

        T data  = ptr.data;
        prv.next = null;
        size--;
        return data;

    }


    public boolean isEmpty() {
        return this.head == null;
    }

    public int size() {
        return this.size;
    }
}

public class GenericStackUsingLinkedList<T> {

    private LinkedList<T> list ;

    public GenericStackUsingLinkedList() {
        this.list = new LinkedList<>();
    }

    public void push(T data) {
        list.pushAtEnd(data);
    }

    public T pop() {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Stack is empty");
        }
        return list.deleteAtEnd();
    }

    public boolean isEmpty() {
       return list.isEmpty();
    }

    public int size() {
        return list.size();
    }


    public static void main(String[] args) {
        GenericStackUsingLinkedList<Integer> stack = new GenericStackUsingLinkedList<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println(stack.pop()); // 30
        System.out.println(stack.pop()); // 20
        System.out.println(stack.pop()); // 10
        System.out.println(stack.pop()); // null
    }

}
