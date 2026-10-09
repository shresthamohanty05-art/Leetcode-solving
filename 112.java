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
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) {
    return false;
}
        return helper(root, targetSum , root.val);     
    }

    public boolean helper(TreeNode root, int targetSum , int current){

       if(root == null){
        return false;
       }

       if(root.left == null && root.right == null){
        if(current == targetSum){
            return true ;
        }
       }

        boolean leftNode = helper(root.left, targetSum , current+(root.left == null?0: root.left.val));
         boolean rightNode = helper(root.right, targetSum , current+(root.right==null? 0: root.right.val));
        return leftNode || rightNode ;
        }
}

