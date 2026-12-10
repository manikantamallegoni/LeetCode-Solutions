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
    public int pairSum(ListNode head) {
        int maxsum=0;
      
        ListNode s=head;
        ListNode f=head;
        while(f!=null&& f.next!=null){
            
            s=s.next;
            f=f.next.next;
    
        }

        
        ListNode prev=null;
        ListNode curr=s;
        //reversing the second halfff
        while(curr!=null){
            ListNode next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;

        }
    ListNode first=head;
        ListNode sec=prev;
     
        
        while(sec!=null){
               int sum=first.val+sec.val;
            maxsum=Math.max(maxsum,sum);
            first=first.next;
            sec=sec.next;
        }

      return maxsum;
    }
}