import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

import HelperFiles.TreeNode;

public class P145_Binary_Tree_Postorder_Traversal {
    public List<Integer> postorderTraversal(TreeNode root) {
        LinkedList<Integer> list = new LinkedList<>();

        if (root == null)
            return list;

        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);

        while (!stack.isEmpty()) {
            TreeNode crr = stack.pop();
            if (crr.left != null)
                stack.push(crr.left);
            if (crr.right != null)
                stack.push(crr.right);
            list.addFirst(crr.val);
        }

        return list;
    }
}
