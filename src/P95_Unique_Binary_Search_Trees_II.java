import java.util.ArrayList;
import java.util.List;

import HelperFiles.TreeNode;

public class P95_Unique_Binary_Search_Trees_II {
    public List<TreeNode> generateTrees(int n) {
        if (n == 0) {
            return new ArrayList<>();
        }
        return generateTreesHelper(1, n);
    }

    private List<TreeNode> generateTreesHelper(int start, int end) {
        List<TreeNode> trees = new ArrayList<>();

        if (start > end) {
            trees.add(null);
            return trees;
        }

        for (int i = start; i <= end; i++) {
            List<TreeNode> leftSubtrees = generateTreesHelper(start, i - 1);
            List<TreeNode> rightSubtrees = generateTreesHelper(i + 1, end);

            for (int j = 0; j < leftSubtrees.size(); j++) {
                for (int k = 0; k < rightSubtrees.size(); k++) {
                    TreeNode root = new TreeNode(i);
                    root.left = leftSubtrees.get(j);
                    root.right = rightSubtrees.get(k);
                    trees.add(root);
                }
            }
        }

        return trees;
    }
}
