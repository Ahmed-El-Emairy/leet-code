import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

import HelperFiles.TreeNode;

public class P102_Binary_Tree_Level_Order_Traversal {
    public List<List<Integer>> levelOrder(TreeNode root) {

        List<List<Integer>> sol = new LinkedList<>();

        if (root == null)
            return sol;

        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);

        int size = 1;
        List<Integer> temp = new LinkedList<>();
        while (!queue.isEmpty()) {
            size--;
            TreeNode crr = queue.poll();
            temp.addLast(crr.val);

            if (crr.left != null)
                queue.offer(crr.left);
            if (crr.right != null)
                queue.offer(crr.right);

            if (size == 0) {
                sol.addLast(temp);
                temp = new LinkedList<>();
                size = queue.size();
            }
        }

        return sol;
    }
}
