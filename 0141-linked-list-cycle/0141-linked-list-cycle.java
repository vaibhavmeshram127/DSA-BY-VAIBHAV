/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        if(head==null || head.next==null){
            return false;
        }
        ListNode Slow=head;
        ListNode Fast=head;
        do{
            Slow=Slow.next;
            Fast=Fast.next.next;
        }while(Slow!=Fast && Fast!=null &&Fast.next!=null);
        if(Slow==Fast){
            return true;
        }
        return false;
        
    }
}