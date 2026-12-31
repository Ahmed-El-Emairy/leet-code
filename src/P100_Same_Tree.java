import HelperFiles.TreeNode;

public class P100_Same_Tree {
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
                isSameTree(p.left, q.left) &&
                isSameTree(p.right, q.right);
    }
}
