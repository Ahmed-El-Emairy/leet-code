import java.util.ArrayDeque;
import java.util.Deque;

public class P232_Implement_Queue_using_Stacks {

}

class MyQueue {

    Deque<Integer> stack;

    public MyQueue() {
        stack = new ArrayDeque<>();
    }

    public void push(int x) {
        stack.push(x);
    }

    public int pop() {
        Deque<Integer> temp = new ArrayDeque<>();
        while (!stack.isEmpty())
            temp.push(stack.pop());
        int res = temp.pop();
        while (!temp.isEmpty())
            stack.push(temp.pop());
        return res;
    }

    public int peek() {
        Deque<Integer> temp = new ArrayDeque<>();
        while (!stack.isEmpty())
            temp.push(stack.pop());
        int res = temp.peek();
        while (!temp.isEmpty())
            stack.push(temp.pop());
        return res;
    }

    public boolean empty() {
        return stack.isEmpty();
    }
}