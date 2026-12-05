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

        ListNode curr=head;

        int len=0;

        while(curr!=null){
            curr=curr.next;
            len++;
        }

        int remIdx=len-n;

        if(remIdx==0){
            return head.next;
        }

        int idx=0;

        curr=head;

        while(idx!=(remIdx-1)){
            curr=curr.next;
            idx++;
        }

        ListNode temp=curr.next;
        curr.next=null;
        if(temp.next!=null){
            curr.next=temp.next;
        }
        temp.next=null;

        return head;

    }
}
