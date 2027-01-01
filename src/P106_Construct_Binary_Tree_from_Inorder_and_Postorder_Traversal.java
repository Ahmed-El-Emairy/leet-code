import HelperFiles.TreeNode;

public class P106_Construct_Binary_Tree_from_Inorder_and_Postorder_Traversal {
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        return buildTreeHelper(inorder, postorder, postorder.length - 1, 0, 0, inorder.length - 1);
    }

    private TreeNode buildTreeHelper(int[] inorder, int[] postorder, int postSI, int postEI, int inSI, int inEI) {

        if (postSI < postEI || inSI > inEI) {
            return null;
        }

        TreeNode node = new TreeNode(postorder[postSI]);

        int i;
        for (i = inSI; i <= inEI; i++) {
            if (inorder[i] == postorder[postSI])
                break;
        }

        int rightSize = inEI - i;

        node.left = buildTreeHelper(inorder, postorder,
                postSI - 1 - rightSize, postEI,
                inSI, i - 1);

        node.right = buildTreeHelper(inorder, postorder,
                postSI - 1, postSI - rightSize,
                i + 1, inEI);

        return node;
    }
}
