import HelperFiles.TreeNode;
import java.util.ArrayList;
import java.util.List;

public class P98_Validate_Binary_Search_Tree {
    public boolean isValidBST(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        inOrder(root, list);

        for (int i = 0; i < list.size() - 1; i++) {
            if (list.get(i) >= list.get(i + 1)) {
                return false;
            }
        }

        return true;
    }

    private void inOrder(TreeNode crr, List<Integer> list) {
        if (crr == null) {
            return;
        }
        inOrder(crr.left, list);
        list.add(crr.val);
        inOrder(crr.right, list);
    }
}
