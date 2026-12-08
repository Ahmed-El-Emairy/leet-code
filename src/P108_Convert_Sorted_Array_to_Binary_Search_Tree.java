import HelperFiles.TreeNode;

public class P108_Convert_Sorted_Array_to_Binary_Search_Tree {
    public TreeNode sortedArrayToBST(int[] nums) {
        return sortedArrayToBSTHelper(nums, 0, nums.length - 1);
    }

    private TreeNode sortedArrayToBSTHelper(int[] nums, int lI, int rI) {
        if (lI > rI || nums.length == 0)
            return null;
        int mI = (lI + rI) / 2;
        TreeNode node = new TreeNode(nums[mI]);
        node.left = sortedArrayToBSTHelper(nums, lI, mI - 1);
        node.right = sortedArrayToBSTHelper(nums, mI + 1, rI);

        return node;
    }
}
