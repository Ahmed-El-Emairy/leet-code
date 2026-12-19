import java.util.LinkedList;

public class P155_Min_Stack {

}

class MinStack {

    LinkedList<Integer> values;
    LinkedList<Integer> mins;

    public MinStack() {
        values = new LinkedList<>();
        mins = new LinkedList<>();
    }

    public void push(int value) {
        values.addFirst(value);
        if (!mins.isEmpty())
            mins.addFirst(Math.min(mins.getFirst(), value));
        else
            mins.addFirst(value);
    }

    public void pop() {
        values.removeFirst();
        mins.removeFirst();
    }

    public int top() {
        return values.getFirst();
    }

    public int getMin() {
        return mins.getFirst();
    }
}
