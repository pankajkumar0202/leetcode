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
    public ListNode mergeKLists(ListNode[] lists) {

        List<Integer>ans = new ArrayList<>();

        for(int i = 0; i<lists.length; i++) {

            ListNode temp = lists[i];

           while(temp != null) {

              ans.add(temp.val);
              temp = temp.next;
            } 
        }
         
        Collections.sort(ans);
        ListNode first = new ListNode(0);
        ListNode second = first;
        
        for(int i: ans) {

            first.next = new ListNode(i);
            first = first.next;
        }

        return second.next;
    }
}