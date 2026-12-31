import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

import HelperFiles.TreeNode;

public class P103_Binary_Tree_Zigzag_Level_Order_Traversal {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> sol = new LinkedList<>();

        if (root == null)
            return sol;

        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);

        int size = 1;
        boolean leftToRight = true;
        List<Integer> temp = new LinkedList<>();
        while (!queue.isEmpty()) {
            size--;
            TreeNode crr = queue.poll();
            if (leftToRight)
                temp.addLast(crr.val);
            else
                temp.addFirst(crr.val);

            if (crr.left != null)
                queue.offer(crr.left);
            if (crr.right != null)
                queue.offer(crr.right);

            if (size == 0) {
                sol.addLast(temp);
                temp = new LinkedList<>();
                size = queue.size();
                leftToRight = !leftToRight;
            }
        }

        return sol;
    }
}
