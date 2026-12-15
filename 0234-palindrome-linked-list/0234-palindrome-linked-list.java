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
      
        if(head==null || head.next==null)return true;
        ListNode slow=head;
        ListNode fast=head;

        while(fast!=null&& fast.next!=null){
     
            slow=slow.next;
                   fast=fast.next.next;
        }
        //reversing the second half
          boolean polindrome=true;
        ListNode secondHalf=reverseList(slow);
        ListNode secondHalfCopy= secondHalf;
        ListNode firstHalf=head;
        while(secondHalf!=null){
            if(firstHalf.val!=secondHalf.val){
                polindrome=false;
                break;
            }
             firstHalf=firstHalf.next;
        secondHalf=secondHalf.next;
      

        }
       
return polindrome;
        

    }

    public  ListNode reverseList(ListNode head){
        ListNode prev=null;
        ListNode curr=head;
        while(curr!=null){
            ListNode next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        return prev;
    }
}