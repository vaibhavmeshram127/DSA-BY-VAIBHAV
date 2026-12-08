/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public boolean isPalindrome(ListNode head) {
        ListNode middle=mid(head);
        ListNode start=head;
        ListNode end=reverse(middle);
        while(start!=null && end!=null){
            if(start.val!=end.val){
                return false;
            }
            start=start.next;
            end=end.next;
        }
        return true;
        
    }
    public ListNode mid(ListNode head){
        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;

    }
    public ListNode reverse(ListNode head){
        ListNode prev=null;
        ListNode current=head;
        ListNode next=current.next;
        while(current!=null){
            current.next=prev;
            prev=current;
            current=next;
            if(next!=null){
                next=next.next;
            }
            

        }
        return prev;
    }
}