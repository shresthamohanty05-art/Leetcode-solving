import java.util.ArrayList;
import java.util.List;


   class TreeNode {
     int val;
     TreeNode left;
     TreeNode right;
      TreeNode() {}
      TreeNode(int val) { this.val = val; }
      TreeNode(int val, TreeNode left, TreeNode right) {
          this.val = val;
          this.left = left;
         this.right = right;
     }
 }
 
class Solution {
public List<String> binaryTreePaths(TreeNode root) {
List<String> paths = new ArrayList<>();
helper(root, "", paths);
return paths;
}

public void helper(TreeNode node, String path, List<String> paths) {
    if (node == null) {
        return;
    }

    if (!path.isEmpty()) {
        path += "->";
    }
    path += node.val;

    if (node.left == null && node.right == null) {
        paths.add(path);
        return;
    }

    helper(node.left, path, paths);
    helper(node.right, path, paths);
}

}

