import HelperFiles.TreeNode;

public class P104_Maximum_Depth_of_Binary_Tree {
    public int maxDepth(TreeNode root) {
        return maxDepthHelper(root, 1, 0);
    }

    public int maxDepthHelper(TreeNode node, int depth, int maxDepth) {
        if (node == null)
            return maxDepth;
        return Math.max(
                maxDepthHelper(node.left, depth + 1, Math.max(depth, maxDepth)),
                maxDepthHelper(node.right, depth + 1, Math.max(depth, maxDepth)));
    }
}
