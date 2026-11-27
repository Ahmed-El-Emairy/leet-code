import HelperFiles.ListNode;

public class P2_Add_Two_Numbers {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode sol = new ListNode();
        ListNode temp = sol;
        ListNode p1 = l1;
        ListNode p2 = l2;
        int carry = 0;
        while (p1 != null || p2 != null) {
            temp.next = new ListNode();
            temp = temp.next;
            int total = carry;
            if (p1 != null) {
                total += p1.val;
                p1 = p1.next;
            }
            if (p2 != null) {
                total += p2.val;
                p2 = p2.next;
            }
            carry = total / 10;
            temp.val = total % 10;
        }
        if (carry != 0)
            temp.next = new ListNode(carry);
        return sol.next;
    }
}
