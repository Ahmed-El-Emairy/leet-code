import java.util.Stack;

import HelperFiles.TreeNode;

public class P230_Kth_Smallest_Element_in_a_BST {
    public int kthSmallest(TreeNode root, int k) {
        BSTIterator st = new BSTIterator(root);
        int val = -1;
        for (int i = 1; i <= k; i++)
            val = st.next();
        return val;
    }
}

class BSTIterator {
    private Stack<TreeNode> stack = new Stack<TreeNode>();

    public BSTIterator(TreeNode root) {
        TreeNode temp = root;
        while (temp != null) {
            stack.push(temp);
            temp = temp.left;
        }
    }

    public int next() {
        TreeNode temp = stack.pop();
        int val = temp.val;
        temp = temp.right;
        while (temp != null) {
            stack.push(temp);
            temp = temp.left;
        }
        return val;
    }
}
