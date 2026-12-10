import java.util.Stack;

import HelperFiles.TreeNode;

public class P173_Binary_Search_Tree_Iterator {

    private class BSTIterator {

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

        public boolean hasNext() {
            return !stack.isEmpty();
        }
    }

}
