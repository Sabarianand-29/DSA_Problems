package LinkedList;

// https://leetcode.com/problems/sort-list/
public class LeetCode_148{
public ListNode sortList(ListNode head) {
        if(head==null || head.next==null){
            return head;
        }

        ListNode mid = getmid(head);
        ListNode left = sortList(head);
        ListNode right = sortList(mid);
        
        return merge(left, right);
    }

    public ListNode getmid(ListNode head){
        ListNode slow = head;
        ListNode fast = head;
        ListNode prev = null;

        while(fast!=null && fast.next!=null){
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

       prev.next = null;
        return slow;
    }

    public ListNode merge(ListNode list1, ListNode list2){
        ListNode dummyhead = new ListNode();
        ListNode tail = dummyhead;

        while(list1!=null && list2!=null){
            if(list1.val<list2.val){
                tail.next = list1;
                list1 = list1.next;
                tail = tail.next;
            }else{
                tail.next = list2;
                list2 = list2.next;
                tail = tail.next;
            }
        }

        tail.next = (list1!=null)?list1:list2;
        return dummyhead.next;
    }}