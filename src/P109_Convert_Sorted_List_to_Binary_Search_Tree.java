import HelperFiles.ListNode;
import HelperFiles.TreeNode;

public class P109_Convert_Sorted_List_to_Binary_Search_Tree {
    public TreeNode sortedListToBST(ListNode head) {
        if (head == null)
            return null;
        if (head.next == null)
            return new TreeNode(head.val);

        ListNode slowP = head;
        ListNode slowPointerPrev = null;
        ListNode fastP = head;

        while (fastP != null && fastP.next != null) {
            slowPointerPrev = slowP;
            slowP = slowP.next;
            fastP = fastP.next.next;
        }

        TreeNode node = new TreeNode(slowP.val);
        slowPointerPrev.next = null;
        node.left = sortedListToBST(head);
        node.right = sortedListToBST(slowP.next);

        return node;
    }
}
