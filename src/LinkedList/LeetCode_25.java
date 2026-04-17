package LinkedList;

// https://leetcode.com/problems/reverse-nodes-in-k-group/
public class LeetCode_25 {
	 public ListNode reverseKGroup(ListNode head, int k) {
	        if(k<=1 || head == null){
	            return head;
	        }

	        ListNode current = head;
	        ListNode prev = null;

	        int length = getlength(head);
	        int count = length/k;
	        while(count>0){
	            ListNode last = prev;
	            ListNode newEnd = current;
	            ListNode next = current.next;

	            for(int i=0; current!=null && i<k; i++){
	                current.next = prev;
	                prev = current;
	                current = next;
	                if(next!=null){
	                    next = next.next;
	                }
	            }

	            if(last!=null){
	                last.next = prev;
	            }else{
	                head = prev;
	            }

	            newEnd.next = current;
	            prev = newEnd;
	            count--;
	        }

	        return head;
	        
	    }

	    int getlength(ListNode head){
	        int length =0;
	        while(head!=null){
	            length++;
	            head = head.next;
	        }

	        return length;
	    }

}
