import HelperFiles.ListNode;

public class P83_Remove_Duplicates_from_Sorted_List {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode temp = head;
        ListNode originalNode = head;

        if (temp == null || temp.next == null)
            return head;

        while (temp.next != null) {
            if (temp.next.val != temp.val) {
                originalNode.next = temp.next;
                originalNode = originalNode.next;
            }
            temp = temp.next;
        }
        originalNode.next = null;

        return head;
    }
}
