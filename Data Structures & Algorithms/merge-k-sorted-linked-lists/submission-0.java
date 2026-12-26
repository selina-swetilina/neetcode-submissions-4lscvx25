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
    public ListNode mergeTwo(ListNode list1, ListNode list2){
        if(list1 == null){
            return list2;
        }
        else if(list2 == null){
            return list1;
        }
        ListNode head = new ListNode();
        if(list1.val <= list2.val){
            ListNode temp = new ListNode(list1.val);
            head = temp;
            list1 = list1.next;
        } 
        else{
            ListNode temp = new ListNode(list2.val);
            head = temp;
            list2 = list2.next;
        }
        ListNode prev = head;
        while(list1 != null && list2 != null ){
            if(list1.val <= list2.val){
                ListNode temp = new ListNode(list1.val);
                prev.next = temp;
                list1 = list1.next;
            }
            else{
                ListNode temp = new ListNode(list2.val);
                prev.next = temp;
                list2 = list2.next;
            }
            prev = prev.next;
        }
        while(list1 != null){
            ListNode temp = new ListNode(list1.val);
            prev.next = temp;
            list1 = list1.next;
            prev = prev.next;
        }
        while(list2 != null){
            ListNode temp = new ListNode(list2.val);
            prev.next = temp;
            list2 = list2.next;
            prev = prev.next;
        }
        return head;
    }



    public ListNode mergeKLists(ListNode[] lists) {
        int n = lists.length;
        if(n == 0){
            return null;
        }
        while(n != 1){
            int m = 0;
            if(n % 2 == 0){
                n = n / 2;
            }
            else{
                n = n / 2 + 1;
                m = 1;
            }
            ListNode arr[] = new ListNode[n];
            if(m == 0){
                int k = 0;
                int i = 0;
                int j = 1;
                while(j < lists.length){
                    arr[k] = mergeTwo(lists[i], lists[j]);
                    k++;
                    i = i + 2;
                    j = j + 2;
                }
            }
            else{
                int k = 0;
                int i = 0;
                int j = 1;
                while(j < lists.length - 1){
                    arr[k] = mergeTwo(lists[i], lists[j]);
                    k++;
                    i = i + 2;
                    j = j + 2;
                }
                arr[k] = lists[lists.length - 1];
            }
            lists = arr;
            n = lists.length;
        }
    return lists[0];  

        
    }
}