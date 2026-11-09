# Stack in Java -- Concept Notes

## 1. What is a Stack?

A **Stack** is a linear data structure that follows **LIFO (Last In,
First Out)**. The last element inserted is the first element removed.

Think of a pile of plates: you place a new plate on top and normally
remove the top plate first.

``` text
TOP -> 30
       20
       10
```

Insertion and deletion happen at one end called `TOP`.

## 2. Core operations

  Operation     Meaning                                Typical time
  ------------- ------------------------------------ --------------
  `push(x)`     Insert `x` at the top                          O(1)
  `pop()`       Remove and return the top element              O(1)
  `peek()`      Return the top without removing it             O(1)
  `isEmpty()`   Check whether the stack is empty               O(1)
  `size()`      Number of stored elements                      O(1)
  Search        Find an element                                O(n)

`pop()` changes the stack; `peek()` does not.

## 3. Example: trace the operations

Start with an empty stack.

``` text
push(10)  -> [10]
push(20)  -> [10, 20]       TOP = 20
push(30)  -> [10, 20, 30]   TOP = 30
pop()     -> removes 30     [10, 20]
peek()    -> returns 20     [10, 20]
```

The rightmost item in this representation is the top.

## 4. Stack in Java with `Stack`

Java provides `java.util.Stack`.

``` java
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println(stack.peek()); // 30
        System.out.println(stack.pop());  // 30
        System.out.println(stack);        // [10, 20]
        System.out.println(stack.size()); // 2
        System.out.println(stack.isEmpty()); // false
    }
}
```

Use wrapper types such as `Integer`, not primitive types such as `int`,
with Java collections.

## 5. Recommended modern approach: `Deque` with `ArrayDeque`

For ordinary single-threaded stack usage, Java documentation generally
recommends `Deque` implementations over the legacy `Stack` class.

``` java
import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    public static void main(String[] args) {
        Deque<Integer> stack = new ArrayDeque<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println(stack.peek()); // 30
        System.out.println(stack.pop());  // 30
        System.out.println(stack);        // [20, 10]
    }
}
```

For DSA exercises, either API may appear. Know both, and understand that
`push`, `pop`, and `peek` operate at the deque's front.

## 6. Implementing a stack using an array

An array-based implementation helps explain what happens internally.

-   `arr[]` stores values.
-   `top` stores the index of the current top item.
-   `top = -1` means the stack is empty.
-   For an array of capacity `n`, `top == n - 1` means it is full.

``` java
public class ArrayStack {
    private final int[] arr;
    private int top;

    public ArrayStack(int capacity) {
        arr = new int[capacity];
        top = -1;
    }

    public void push(int value) {
        if (top == arr.length - 1) {
            System.out.println("Stack Overflow");
            return;
        }
        top++;
        arr[top] = value;
    }

    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack Underflow");
        }
        int removed = arr[top];
        top--;
        return removed;
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return arr[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public int size() {
        return top + 1;
    }
}
```

### Why does `push` increment `top` first?

Initially `top = -1`. On the first push, `top++` makes it `0`, so the
new value is stored at `arr[0]`. The next push stores at index `1`, and
so on.

### Why does `pop` decrement `top`?

The current top is at `arr[top]`. Save that value, then decrement `top`.
The old array slot may still physically contain the old number, but it
is no longer part of the logical stack and can be overwritten by a
future push.

## 7. Overflow and underflow

-   **Overflow:** trying to push into a full fixed-capacity array stack.
-   **Underflow:** trying to pop from an empty stack.
-   Java's `Stack.pop()` and `Stack.peek()` throw `EmptyStackException`
    when empty.
-   `ArrayDeque.pop()` throws `NoSuchElementException` when empty.
-   Always check `isEmpty()` or handle the relevant exception.

## 8. Where are stacks used?

1.  **Function calls and recursion:** the runtime call stack tracks
    active method calls and their local execution state.
2.  **Undo/redo:** recent actions can be stored so the latest action can
    be reversed first.
3.  **Browser navigation:** history navigation can be modelled using
    stack-like structures.
4.  **Balanced brackets:** opening brackets are pushed; closing brackets
    must match the most recent unmatched opening bracket.
5.  **Expression evaluation:** stacks help evaluate postfix expressions
    and convert expressions.
6.  **Depth-first search (DFS):** an explicit stack can manage which
    node to explore next.
7.  **Monotonic stack problems:** maintain elements in increasing or
    decreasing order to solve next-greater/next-smaller problems
    efficiently.

## 9. Monotonic Stack -- an important DSA pattern

A **monotonic stack** is a stack whose values (or indices corresponding
to values) are maintained in increasing or decreasing order.

Example: Next Greater Element

``` text
Input:  [4, 5, 2, 10, 8]
Output: [5, 10, 10, -1, -1]
```

For each value, find the first greater value to its right. A monotonic
decreasing stack of indices can solve this in O(n) time because each
index is pushed and popped at most once.

Do not confuse a monotonic stack with a separate data structure: it is a
technique built using an ordinary stack.

## 10. Complexity

  Operation / task                 Time complexity
  ------------------------------ -----------------
  Push                                        O(1)
  Pop                                         O(1)
  Peek                                        O(1)
  Is empty                                    O(1)
  Size                                        O(1)
  Search                                      O(n)
  Traverse all elements                       O(n)
  Typical monotonic-stack scan                O(n)

An array stack uses O(n) space for capacity `n`. A stack holding `k`
elements uses O(k) space.

## 11. Common mistakes

-   Calling `pop()` or `peek()` without checking for an empty stack.
-   Thinking `peek()` removes the top element.
-   Forgetting that array indices start at `0`, so an empty stack starts
    with `top = -1`.
-   Confusing the bottom with the top.
-   Assuming a popped array value must be physically erased; decreasing
    `top` is enough for a basic integer stack.
-   Using nested loops unnecessarily when a monotonic stack can often
    solve a next-greater/next-smaller problem in O(n).

## 12. Suggested learning order

1.  Implement stack using an array.
2.  Practise push, pop, peek, and empty checks.
3.  Valid Parentheses.
4.  Min Stack.
5.  Next Greater Element.
6.  Daily Temperatures.
7.  Stock Span.
8.  Largest Rectangle in Histogram.

## Quick revision

-   Stack = LIFO.
-   Insert = `push`.
-   Remove = `pop`.
-   Inspect top = `peek`.
-   Empty array stack = `top == -1`.
-   Fixed array stack full = `top == arr.length - 1`.
-   Stack operations at the top are O(1).
