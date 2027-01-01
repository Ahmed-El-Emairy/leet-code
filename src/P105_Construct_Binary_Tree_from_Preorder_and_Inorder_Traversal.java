import HelperFiles.TreeNode;

public class P105_Construct_Binary_Tree_from_Preorder_and_Inorder_Traversal {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return buildTreeHelper(preorder, inorder, 0, preorder.length - 1, 0, inorder.length - 1);
    }

    private TreeNode buildTreeHelper(int[] preorder, int[] inorder, int preSI, int preEI, int inSI, int inEI) {

        if (preSI > preEI || inSI > inEI) {
            return null;
        }

        TreeNode node = new TreeNode(preorder[preSI]);

        int i;
        for (i = inSI; i <= inEI; i++) {
            if (preorder[preSI] == inorder[i])
                break;
        }

        int leftSize = i - inSI;

        node.left = buildTreeHelper(preorder, inorder,
                preSI + 1, preSI + leftSize,
                inSI, i - 1);

        node.right = buildTreeHelper(preorder, inorder,
                preSI + leftSize + 1, preEI,
                i + 1, inEI);

        return node;
    }
}
