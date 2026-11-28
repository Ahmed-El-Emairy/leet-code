import java.util.List;

import HelperFiles.ListNode;

public class P24_Swap_Nodes_in_Pairs {
    public ListNode swapPairs(ListNode head) {
        if (head == null || head.next == null)
            return head;
        ListNode n1 = head;
        ListNode n2 = head.next;

        head = head.next;
        ListNode prevEnd = null;
        while (n1 != null && n2 != null) {
            ListNode temp = n2.next;
            n2.next = n1;
            n1.next = temp;

            if (prevEnd != null)
                prevEnd.next = n2;
            prevEnd = n1;

            n1 = n1.next;
            if (n1 != null)
                n2 = n1.next;

        }

        return head;
    }
}
