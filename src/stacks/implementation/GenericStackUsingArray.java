package stacks.implementation;

@SuppressWarnings("unchecked")
class Stack<T> {

    private T[] array;
    private int size;
    private int capacity;

    public Stack(int capacity) {
        this.capacity = capacity;
        array = (T[]) new Object[capacity];
    }

    public Stack() {
        capacity = 10;
        array = (T[]) new Object[capacity];
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return capacity;
    }

    public T[] getArray() {
        return array;
    }

    public void setCapacity(int newCapacity) {
        this.capacity = newCapacity;
    }


    // Generally a Stack has 4 methods - isEmpty, push, pop ,peek
    public void push(T item) {
        if (size == capacity) {
            // this function resize is optional , generally used to make it dynamic,
            // rather than throwing stackoverflow error , it just increase it capacity to have more elements


          // resize(capacity * 2);
            throw new StackOverflowError("Stack is full");
        }
        array[size++] = item;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public T pop() {
        if (size == 0) {
            throw new IllegalStateException("Stack is empty - Underflow");
        }
        return array[--size];
    }

    public T peek() {
        if (size == 0) {
            throw new IllegalStateException("Stack is empty - Underflow");
        }
        return array[size - 1];
    }

    public void resize(int newCapacity) {
        T[] newArray = (T[]) new Object[newCapacity];
        capacity = newCapacity;
        for (T item : array) {
            newArray[size++] = item;
        }
        array = newArray;
    }

}


class CustomStackImplement {

    public static void main(String[] args) {

        Stack<Integer> intStack = new Stack<>(5);

        System.out.println("Pushing elements...");
        intStack.push(10);
        intStack.push(20);
        intStack.push(30);

        System.out.println("Top element (peek): " + intStack.peek());
        System.out.println("Stack size: " + intStack.getSize());

        System.out.println("Popping elements...");
        while (!intStack.isEmpty()) {
            System.out.println("Popped: " + intStack.pop());
        }
    }

}