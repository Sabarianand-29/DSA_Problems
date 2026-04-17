package LinkedList;

// https://leetcode.com/problems/middle-of-the-linked-list/
public class LeetCode_876{
public ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
        
    }}