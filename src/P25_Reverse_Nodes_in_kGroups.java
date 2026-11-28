import HelperFiles.ListNode;

public class P25_Reverse_Nodes_in_kGroups {
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k <= 1)
            return head;

        ListNode crr = head;
        ListNode nextSP = head;
        ListNode lastGroupTail = null;

        while (crr != null) {
            int count = 0;
            while (count < k && nextSP != null) {
                nextSP = nextSP.next;
                count++;
            }

            if (count < k) {
                if (lastGroupTail != null) {
                    lastGroupTail.next = crr;
                }
                break;
            }

            ListNode prev = null;
            ListNode currNode = crr;
            while (currNode != nextSP) {
                ListNode tempNext = currNode.next;
                currNode.next = prev;
                prev = currNode;
                currNode = tempNext;
            }

            if (lastGroupTail != null) {
                lastGroupTail.next = prev;
            } else {
                head = prev;
            }

            lastGroupTail = crr;
            crr = nextSP;
        }

        return head;
    }
}
