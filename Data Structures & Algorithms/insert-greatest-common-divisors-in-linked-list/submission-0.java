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
    static int gcd(int a, int b){
        if(b == 0){
            return a;
        }
        return gcd(b, a % b);
    }
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        ListNode temp = head.next;
        ListNode prev = head;
        while(temp != null){
            int a = prev.val;
            int b = temp.val;
            int gcd = gcd(a, b);
            ListNode mid = new ListNode();
            mid.val = gcd;
            prev.next = mid;
            mid.next = temp;
            prev = temp;
            temp = temp.next;
        }
        return head;
    }
}