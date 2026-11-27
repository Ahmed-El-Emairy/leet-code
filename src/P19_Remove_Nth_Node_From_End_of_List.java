import HelperFiles.ListNode;

public class P19_Remove_Nth_Node_From_End_of_List {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int size = getSize(head);

        if (size < 2)
            return null;
        if (size == n)
            return head.next;

        ListNode temp = head;
        for (int i = 0; i < size - n - 1; i++) {
            temp = temp.next;
        }
        if (n == 1)
            temp.next = null;
        else
            temp.next = temp.next.next;
        return head;
    }

    private int getSize(ListNode l) {
        int size = 0;
        ListNode temp = l;
        while (temp != null) {
            size += 1;
            temp = temp.next;
        }
        return size;
    }
}
