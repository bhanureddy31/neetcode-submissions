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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head==null) return null;
        ListNode te=head;
        int l=0;
        while(te!=null){
            l++;
            te=te.next;
        }
        if(l==n) return head.next;
        ListNode t=head;
        for(int i=0;i<l-n-1;i++){
            t=t.next;
        }
        t.next=t.next.next;
        return head; 
    }
}
