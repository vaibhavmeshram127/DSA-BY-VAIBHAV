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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null){
            return head;
        }
        ListNode len=head;
        int count=0;
        
        while(len!=null){
            len=len.next;
            count++;
        }
        k=k%count;
        if(k==0){
            return head;
        }
        ListNode reff=head;
        for(int i=0;i<count-k-1;i++){
            reff=reff.next;   
        }
        ListNode last=head;
        while(last.next!=null){
            
            last=last.next;
        }
        ListNode h1=reff.next;
        last.next=head;
        reff.next=null;
        return h1;
    

        
    }
}