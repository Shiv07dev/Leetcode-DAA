class Solution {

    public Node intersect(Node quadTree1, Node quadTree2) {

        // 1 OR anything = 1
        if (quadTree1.isLeaf) {
            return quadTree1.val ? quadTree1 : quadTree2;
        }

        // 1 OR anything = 1
        // 0 OR anything = anything
        if (quadTree2.isLeaf) {
            return quadTree2.val ? quadTree2 : quadTree1;
        }

        // Both are internal nodes → divide
        Node topLeft = intersect(
            quadTree1.topLeft,
            quadTree2.topLeft
        );

        Node topRight = intersect(
            quadTree1.topRight,
            quadTree2.topRight
        );

        Node bottomLeft = intersect(
            quadTree1.bottomLeft,
            quadTree2.bottomLeft
        );

        Node bottomRight = intersect(
            quadTree1.bottomRight,
            quadTree2.bottomRight
        );

        // If all four children are identical leaves,
        // merge them into one leaf.
        if (topLeft.isLeaf &&
            topRight.isLeaf &&
            bottomLeft.isLeaf &&
            bottomRight.isLeaf &&
            topLeft.val == topRight.val &&
            topLeft.val == bottomLeft.val &&
            topLeft.val == bottomRight.val) {

            return topLeft;
        }

        // Still an internal node
        return new Node(
            false,
            false,
            topLeft,
            topRight,
            bottomLeft,
            bottomRight
        );
    }
}