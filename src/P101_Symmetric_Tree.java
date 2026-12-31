import HelperFiles.TreeNode;

public class P101_Symmetric_Tree {
    public boolean isSymmetric(TreeNode root) {
        return isSameTree(root.left, root.right);
    }

    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null)
            return true;
        if (p == null && q != null)
            return false;
        if (q == null && p != null)
            return false;
        if (q.val != p.val)
            return false;
        return true &&
                isSameTree(p.left, q.right) &&
                isSameTree(p.right, q.left);
    }
}
