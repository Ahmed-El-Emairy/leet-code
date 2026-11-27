import HelperFiles.ListNode;

public class P21_Merge_Two_Sorted_Lists {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        if (list1 == null)
            return list2;
        if (list2 == null)
            return list1;

        ListNode newHead = null;
        ListNode temp = null;
        ListNode t1 = list1;
        ListNode t2 = list2;
        if (list1.val <= list2.val) {
            newHead = t1;
            t1 = t1.next;
        } else {
            newHead = t2;
            t2 = t2.next;
        }
        temp = newHead;

        while (t1 != null && t2 != null) {
            if (t1.val <= t2.val) {
                temp.next = t1;
                t1 = t1.next;
            } else {
                temp.next = t2;
                t2 = t2.next;
            }
            temp = temp.next;
        }

        if (t1 == null)
            temp.next = t2;
        if (t2 == null)
            temp.next = t1;

        return newHead;
    }
}
