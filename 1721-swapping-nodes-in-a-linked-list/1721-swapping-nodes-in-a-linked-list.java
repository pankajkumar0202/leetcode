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
    public ListNode swapNodes(ListNode head, int k) {

        List<Integer>ans = new ArrayList<>();

        ListNode first = head;

        while(first != null) {

            ans.add(first.val);
            first = first.next;
        }

        int temp = ans.get(k-1);
        int temp1 = ans.get(ans.size() - k);

        ans.set(k-1, temp1);
        ans.set(ans.size() - k, temp);

        ListNode second = new ListNode(0);
        ListNode third = second;
        
        for(int i = 0; i<ans.size(); i++) {
            
            second.next = new ListNode(ans.get(i));
            second = second.next;
            
        }

        return third.next; 
    }
}