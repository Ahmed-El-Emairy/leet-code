import HelperFiles.ListNode;

public class P86_Partition_List {
    public ListNode partition(ListNode head, int x) {

        ListNode smallHead = null;
        ListNode pivot = null;

        ListNode shPointer = null;
        ListNode pPointer = null;

        ListNode crr = head;

        while (crr != null) {
            if (crr.val < x) {
                if (smallHead == null) {
                    smallHead = crr;
                    shPointer = crr;
                } else {
                    shPointer.next = crr;
                    shPointer = shPointer.next;
                }
                if (pPointer != null)
                    pPointer.next = null;
            } else {
                if (pivot == null) {
                    pivot = crr;
                    pPointer = crr;
                } else {
                    pPointer.next = crr;
                    pPointer = pPointer.next;
                }
                if (shPointer != null)
                    shPointer.next = null;
            }
            crr = crr.next;
        }

        if (shPointer == null)
            return head;

        shPointer.next = pivot;
        return smallHead;
    }
}
