package LinkedList;

// https://leetcode.com/problems/reorder-list/description/
public class LeetCode_143 {
	public void reorderList(ListNode head) {
        if(head==null || head.next==null){
            return ;
        }

        ListNode Fhead = head;
        ListNode shead = middle(head);
        ListNode Shead = reverse(shead);

        while(Fhead!=null && Shead!=null){
            ListNode temp = Fhead.next;
            Fhead.next = Shead;
            Fhead=temp;

            temp = Shead.next;
            Shead.next = Fhead;
            Shead = temp;
        }

        if(Fhead!=null){
            Fhead.next = null;
        }

        return;
        
    }

    ListNode middle(ListNode head){
        if(head==null || head.next==null){
            return head;
        }

        ListNode fast = head;
        ListNode slow = head;

        while(fast!=null && fast.next!=null){
            fast = fast.next.next;
            slow = slow.next;
        }

        return slow;
    }

    ListNode reverse(ListNode head){
        ListNode prev = null;
        ListNode pres = head;
        ListNode next = pres.next;

        while(pres!=null){
            pres.next = prev;
            prev = pres;
            pres = next;
            if(next!=null){
                next = next.next;
            }
        }

        return prev;
    }

}
