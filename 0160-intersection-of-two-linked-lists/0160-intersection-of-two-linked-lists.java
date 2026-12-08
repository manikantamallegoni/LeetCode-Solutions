/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        int m=findLength(headA);
        int n=findLength(headB);
        ListNode fp=headA;
        ListNode sp=headB;

        if(m<n){
            int skip=n-m;
            for(int i=0; i<n-m; i++){
                sp=sp.next;
            }
        }
        if(m>n){
            for(int i=0; i<m-n; i++){
                fp=fp.next;
            }
        }
        return findSameNode(fp,sp);
        
    }
    private int findLength(ListNode head){
        ListNode temp=head;
        int length=0;
        while(temp!=null){
            length++;
            temp= temp.next;
        }
        return length;
    }
    private ListNode findSameNode(ListNode fp,ListNode sp){
        while(fp!= null&& sp!=null){
           if(fp==sp){
            return fp;
           }
           else{
            fp=fp.next;
            sp=sp.next;
           }
        }
        return null;
        
    }
}