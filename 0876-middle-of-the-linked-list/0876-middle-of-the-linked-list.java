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
        ListNode fs=head;
        ListNode s=head;
        while(fs!=null&& fs.next!=null){
            s=s.next;
            fs=fs.next.next;
        }
        return s;
        
    }
}