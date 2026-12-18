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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
       ListNode ans =new ListNode(-1);
       ListNode curr=ans;
       ListNode i;
       ListNode j;
       i=list1;
       j=list2;
       while(i!=null&&j!=null){
        if(i.val<=j.val){
            curr.next=i;
            i=i.next;
        }else{
            curr.next=j;
            j=j.next;
        }
        curr=curr.next;
       }
       while(i!=null){
            curr.next=i;
            i=i.next;
            curr=curr.next;
       }
       while(j!=null){
            curr.next=j;
            j=j.next;
            curr=curr.next;
       }
       return ans.next;
    }
}