import java.util.Stack;

public class P150_Evaluate_Reverse_Polish_Notation {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < tokens.length; i++) {
            if (stack.size() >= 2) {
                int res = 0;
                if (tokens[i].equals("/")) {
                    int d1 = stack.pop();
                    int d2 = stack.pop();
                    res = d2 / d1;
                    stack.push(res);
                } else if (tokens[i].equals("*")) {
                    int d1 = stack.pop();
                    int d2 = stack.pop();
                    res = d2 * d1;
                    stack.push(res);
                } else if (tokens[i].equals("-")) {
                    int d1 = stack.pop();
                    int d2 = stack.pop();
                    res = d2 - d1;
                    stack.push(res);
                } else if (tokens[i].equals("+")) {
                    int d1 = stack.pop();
                    int d2 = stack.pop();
                    res = d2 + d1;
                    stack.push(res);
                } else
                    stack.push(Integer.parseInt(tokens[i]));
            } else
                stack.push(Integer.parseInt(tokens[i]));
        }

        return stack.pop();
    }
}
