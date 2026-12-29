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
    public ListNode[] splitListToParts(ListNode head, int k) {
        if (head == null) return new ListNode[k];
        ListNode p = head;
        List<Integer> list = new ArrayList<>();
        while (p != null) {
            list.add(p.val);
            p = p.next;
        }
        int part = list.size() / k; //2
        int expart = list.size() % k;//1
        int len = 0;
        ListNode[] lists = new ListNode[k];
        for (int i = 0; i < lists.length; i++) {
            if (len < list.size()) {
                int newpart = part;//2
                if (expart != 0) {
                    newpart += 1; //3
                    expart--;//0
                }
                ListNode q = new ListNode(list.get(len++));
                p=q;
                newpart--;//2
                for (int j = 0; j < newpart && len < list.size(); j++) {
                    ListNode r = new ListNode(list.get(len++));
                    p.next = r;
                    p=p.next;
                }
                lists[i] = q;
            }
        }
        return lists;
    }
}