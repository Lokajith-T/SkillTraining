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
        ListNode curr = head;
        ListNode first = curr;
        if (head == null || head.next == null || k == 0) {
            return head;
        }
        int … 0;
        ListNode temp = head;
        while (temp != null) {
            length++;
            temp = temp.next;
        }
        k=k%length;
        while(k!=0){
            if(curr.next.next==null){
                ListNode last = curr.next; 
                last.next = first;
                curr.next = null;
                k--;
                first=last;
                curr=first;
            }else{
                curr=curr.next;
            }
        }
        return first;
    }
}
