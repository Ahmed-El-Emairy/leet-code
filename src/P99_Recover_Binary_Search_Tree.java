import HelperFiles.TreeNode;

public class P99_Recover_Binary_Search_Tree {
    TreeNode first;
    TreeNode second;
    TreeNode prev;

    public void recoverTree(TreeNode root) {
        recoverTreeHelper(root);

        int temp = first.val;
        first.val = second.val;
        second.val = temp;
    }

    void recoverTreeHelper(TreeNode node) {
        if (node == null)
            return;

        recoverTreeHelper(node.left);

        if (prev != null && prev.val > node.val) {
            if (first == null)
                first = prev;
            second = node;
        }

        prev = node;

        recoverTreeHelper(node.right);
    }
}
