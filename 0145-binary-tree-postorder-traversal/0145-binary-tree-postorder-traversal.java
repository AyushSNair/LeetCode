/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<Integer> postorderTraversal(TreeNode root) {
        Stack<TreeNode> stk1 = new Stack<>();
        Stack<TreeNode> stk2 = new Stack<>();

        List<Integer> result = new ArrayList<>();

        TreeNode node = root;

        if(node == null){
            return result;
        }
        stk1.push(node);

        while(!stk1.isEmpty()){
            node = stk1.pop();
            stk2.push(node);
            if(node.left != null){
                stk1.push(node.left);
            }

            if(node.right != null){
                stk1.push(node.right);
            }
        }

        while(!stk2.isEmpty()){
            node = stk2.pop();
            result.add(node.val);
        }

        return result;
    }
}