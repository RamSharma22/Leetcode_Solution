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
    public ListNode removeElements(ListNode h, int v) {
        ListNode f = h;
        ListNode s = new ListNode();
        h = s;
        int c = 0;
        while(f != null){
            c = 0;
            if(f.val != v){
                s.next = f;
                s = s.next;
                c = 1;
            }
            f = f.next;
        }
        if( c== 0){
            s.next = null;
        }

        return h.next;
    }
}