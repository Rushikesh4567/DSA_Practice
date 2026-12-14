package Day_41_to_55.Stack;

public class ArrayStack {
    static int top = -1;
    static int[] arr = new int[5];

    static void push(int value) {
        if (top == arr.length - 1) {
            System.out.println("Stack Overflow!");
            return;
        }

        top++;
        arr[top] = value;
    }

    static void pop() {
        if (top == -1) {
            System.out.println("Stack Underflow!");
            return;
        }

        System.out.println("The Removed value is: " + arr[top]);
        top--;
    }

    static void peek() {
        System.out.println("Element at top is: " + arr[top]);
    }

    static boolean isEmpty() {
        return top == -1;
    }

    static int size() {
        return top + 1;
    }

    public static void main(String[] args) {
        push(10);
        push(20);
        push(30);
        push(40);

        pop();

        peek();

        System.out.println("Is Empty: " + isEmpty());
        System.out.println("Size: " + size());
    }
}
