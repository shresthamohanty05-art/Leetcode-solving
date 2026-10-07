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
    public int minDepth(TreeNode root) {
           if (root == null) {
        return 0;
    }

    return helper(root);
    }

    public int helper(TreeNode node){
 if (node.left == null && node.right == null) {
    return 1;
}

if (node.left == null) {
    return 1+helper(node.right);
}

if (node.right == null) {
    return 1+helper(node.left);
}

// both children exist
int left = helper(node.left);
int right = helper(node.right);
return 1 + Math.min(left, right);
}
}