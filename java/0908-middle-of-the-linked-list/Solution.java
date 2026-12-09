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
    public ListNode middleNode(ListNode head) {
                // if(head.next==null){
                //     return null;
                // }
                int s=0;
                ListNode curr=head;
                while(curr!=null){
                    s++;
                    curr=curr.next;
                }
                ListNode curr1=head;
                int m=s/2;
                for(int i=0;i<m;i++){
                    curr1=curr1.next;
                }
                return curr1;
    }
}