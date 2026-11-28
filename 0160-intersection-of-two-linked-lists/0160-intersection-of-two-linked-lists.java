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
    public ListNode solve(ListNode head, int diff){
        ListNode temp = head;
       while(diff>0){
            temp = temp.next;
            diff--;
       }
       return temp;
    }
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        // if(headA == null || headB == null)return null;
        // int count1 = 0;
        // int count2 = 0;
        // ListNode temp1 = headA;
        // ListNode temp2 = headB;
        // while(temp1 != null || temp2 != null){
        //     if(temp1 != null){
        //         count1++;
        //         temp1 = temp1.next;
        //     }
        //     if(temp2 != null){
        //         count2++;
        //         temp2 = temp2.next;
        //     }
        // }
        // boolean flagA = count1 > count2 ? true: false;
        // int diff = Math.abs(count1 - count2);
        // temp1 = headA;
        // temp2 = headB;
        // if(flagA) temp1 = solve(headA, diff);
        // else temp2 = solve(headB, diff);
        // System.out.println(temp1.val);
        // while(temp1 != null && temp2 != null){
        //     if(temp1 == temp2)return temp1;
        //     temp1 = temp1.next;
        //     temp2 = temp2.next;
        // }
        // return null;
         ListNode temp1 = headA;
        ListNode temp2 = headB;
        while(temp1 != temp2){
            // if(temp1 == null){
            //     temp1 = headB;
            // }else{
            //     temp1 = temp1.next;
            // }
            // if(temp2 == null)temp2 = headA;
            // else temp2 = temp2.next;
            temp1 = temp1 == null ? headB : temp1.next;
            temp2 = temp2 == null ? headA : temp2.next;
        }
        return temp1;
    }
}