import org.w3c.dom.Node;

public class check {
        public static Node buildTree3(
            int[] preOrder, int[] postOrder,
            int preStart, int preEnd,
            int postStart, int postEnd) {

        // Base case
        if (preStart > preEnd) {
            return null;
        }

        // First element of preorder is the root
        Node node = new Node(preOrder[preStart]);

        // Leaf node
        if (preStart == preEnd) {
            return node;
        }

        // Find the root of the left subtree in postorder
        int index = postStart;

        while (postOrder[index] != preOrder[preStart + 1]) {
            index++;
        }

        // Calculate the number of nodes in the left subtree
        int leftSize = index - postStart + 1;

        // Construct the left subtree
        node.left = buildTree3(
                preOrder, postOrder,
                preStart + 1,
                preStart + leftSize,
                postStart,
                index
        );

        // Construct the right subtree
        node.right = buildTree3(
                preOrder, postOrder,
                preStart + leftSize + 1,
                preEnd,
                index + 1,
                postEnd - 1
        );

        return node;
    }
    
}
