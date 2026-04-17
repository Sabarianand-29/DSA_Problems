package LinkedList;

// https://leetcode.com/problems/reverse-linked-list-ii/description/
public class LeetCode_92{
 public ListNode reverseBetween(ListNode head, int left, int right) {
        if(left==right){
            return head;
        }

        ListNode prev = null;
        ListNode pres = head;

        for(int i=0; pres!=null && i<left-1; i++){
            prev = pres;
            pres = pres.next;
        }

        ListNode last = prev;
        ListNode newEnd = pres;
        ListNode next = pres.next;
        
        for(int i=0; pres!=null && i<=right-left;i++){
            pres.next = prev;
            prev = pres;
            pres = next;
            if(next!=null){
                next = next.next;
            }
        }

        if(last!=null){
            last.next = prev;
        }else{
            head = prev;
        }

        newEnd.next = pres;
        return head;
    }}