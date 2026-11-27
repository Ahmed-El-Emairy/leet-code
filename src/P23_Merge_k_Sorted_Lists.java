import HelperFiles.ListNode;

public class P23_Merge_k_Sorted_Lists {
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode head = null;
        int leastValIndex = -1;
        int leastVal = Integer.MAX_VALUE;

        for (int i = 0; i < lists.length; i++) {
            if (lists[i] != null && lists[i].val < leastVal) {
                leastVal = lists[i].val;
                head = lists[i];
                leastValIndex = i;
            }
        }

        if (leastValIndex == -1)
            return null;

        lists[leastValIndex] = lists[leastValIndex].next;
        mergeKListsHelper(lists, head);
        return head;
    }

    private void mergeKListsHelper(ListNode[] lists, ListNode head) {
        boolean allEmpty = true;
        for (int i = 0; i < lists.length; i++) {
            if (lists[i] != null)
                allEmpty = false;
        }

        if (allEmpty)
            return;

        ListNode nextNode = null;

        int leastVal = Integer.MAX_VALUE;
        int leastValIndex = -1;
        for (int i = 0; i < lists.length; i++) {
            if (lists[i] != null && lists[i].val < leastVal) {
                leastVal = lists[i].val;
                nextNode = lists[i];
                leastValIndex = i;
            }
        }

        head.next = nextNode;
        lists[leastValIndex] = lists[leastValIndex].next;
        mergeKListsHelper(lists, head.next);
    }
}
