package stacks.implementation;


import java.util.ArrayList;
import java.util.List;

class Stack1<T>{
    private List<T> list ;

    public Stack1(){
        list = new ArrayList<T>();
    }
    public int getSize()
    {
        return list.size();
    }

    public boolean isEmpty()
    {
        return list.isEmpty();
    }

    public void push(T item)
    {
        list.add(item);
    }

    public T pop()
    {
        return list.removeLast();
    }
    public T peek()
    {
        return list.getLast();
    }


}
public class GenericStackUsingList {
    public static void main(String[] args) {
        Stack1<Integer> stack = new Stack1<>();

        System.out.println("Pushing elements...");
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Top element: " + stack.peek());
        System.out.println("Stack size: " + stack.getSize());

        System.out.println("Popping elements...");
        while (!stack.isEmpty()) {
            System.out.println("Popped: " + stack.pop());
        }

        // Uncomment to test underflow
        // stack.pop(); // throws exception
    }
}
