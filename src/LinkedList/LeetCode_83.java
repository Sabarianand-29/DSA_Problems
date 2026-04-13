package LinkedList;

// https://leetcode.com/problems/remove-duplicates-from-sorted-list/description/
public class LeetCode_83 {
	 public ListNode deleteDuplicates(ListNode head) {
	        if(head==null){
	            return head;
	        }

	        ListNode node = head;

	        while(node.next!=null){
	            if(node.val == node.next.val){
	                node.next = node.next.next;
	            }else{
	                node = node.next;
	            }
	        }

	        return head;
	       }

}
