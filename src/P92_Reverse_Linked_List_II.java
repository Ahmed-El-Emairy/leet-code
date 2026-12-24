import java.util.List;

import HelperFiles.ListNode;

public class P92_Reverse_Linked_List_II {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (left == right)
            return head;

        ListNode part2Start;
        ListNode tempTail = head;
        for (int i = 1; i < right; i++) {
            tempTail = tempTail.next;
        }
        part2Start = tempTail.next;
        tempTail.next = null;

        ListNode part1End;
        ListNode tempHead;
        if (left != 1) {
            part1End = head;
            for (int i = 1; i < left - 1; i++)
                part1End = part1End.next;
            tempHead = part1End.next;
            part1End.next = null;
        } else {
            part1End = null;
            tempHead = head;
        }

        ListNode prev = null;
        ListNode crr = tempHead;
        while (crr != null) {
            ListNode temp = crr.next;
            crr.next = prev;
            prev = crr;
            crr = temp;
        }

        tempHead.next = part2Start;
        if (part1End != null) {
            part1End.next = prev;
            return head;
        } else {
            return tempTail;
        }
    }
}
