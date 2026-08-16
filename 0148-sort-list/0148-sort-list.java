class Solution {

    public ListNode sortList(ListNode head) {

        if (head == null || head.next == null) {
            return head;
        }

        // Find length of the linked list
        int length = 0;
        ListNode temp = head;

        while (temp != null) {
            length++;
            temp = temp.next;
        }

        // Dummy node simplifies merging
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        // size = 1, 2, 4, 8, ...
        for (int size = 1; size < length; size *= 2) {

            ListNode current = dummy.next;
            ListNode tail = dummy;

            while (current != null) {

                // First half
                ListNode left = current;

                // Second half
                ListNode right = split(left, size);

                // Remaining part
                current = split(right, size);

                // Merge left and right
                ListNode[] merged = merge(left, right);

                tail.next = merged[0];
                tail = merged[1];
            }
        }

        return dummy.next;
    }

    // Split list after 'size' nodes
    private ListNode split(ListNode head, int size) {

        if (head == null) {
            return null;
        }

        ListNode current = head;

        for (int i = 1; i < size && current.next != null; i++) {
            current = current.next;
        }

        ListNode second = current.next;
        current.next = null;

        return second;
    }

    // Merge two sorted lists
    // Returns {head, tail}
    private ListNode[] merge(ListNode left, ListNode right) {

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        while (left != null && right != null) {

            if (left.val <= right.val) {
                tail.next = left;
                left = left.next;
            } else {
                tail.next = right;
                right = right.next;
            }

            tail = tail.next;
        }

        // Attach remaining nodes
        if (left != null) {
            tail.next = left;
        } else {
            tail.next = right;
        }

        // Find final tail
        while (tail.next != null) {
            tail = tail.next;
        }

        return new ListNode[]{dummy.next, tail};
    }
}