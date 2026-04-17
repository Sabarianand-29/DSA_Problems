package LinkedList;

// https://leetcode.com/problems/palindrome-linked-list/description/
public class LeetCode_234 {
	public boolean isPalindrome(ListNode head) {
        ListNode mid = middle(head);
        ListNode shead = reverse(mid);
        ListNode rereverse = shead;

        while(head!=null && shead!=null){
            if(head.val !=shead.val){
                break;
            }

            head = head.next;
            shead = shead.next;
        }

        reverse(rereverse);

        return shead==null;
        
    }

    public ListNode middle(ListNode head){
        ListNode fast = head;
        ListNode slow = head;

        while(fast!=null && fast.next!=null){
            fast = fast.next.next;
            slow = slow.next;
        }

        return slow;
    }

    public ListNode reverse(ListNode head){
        if(head==null){
            return head;
        }
        ListNode prev = null;
        ListNode pres = head;
        ListNode next = pres.next;

        while(pres!=null ){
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
