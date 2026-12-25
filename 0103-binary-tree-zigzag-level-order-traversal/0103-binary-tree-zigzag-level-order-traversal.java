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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        Queue<TreeNode> queue = new ArrayDeque<>(); 
        TreeNode node = root;
        int l = 1;
        if(node == null){
            return result;
        }
        queue.offer(node);

        while(true){
            if(queue.isEmpty()){
                return result;
            }

            ArrayList<TreeNode> arrList = new ArrayList<>();
            while(!queue.isEmpty()){
                arrList.add(queue.poll());
            }

            for(int i = 0; i < arrList.size(); i++){
                node = arrList.get(i);
                if(node.left != null){
                    queue.offer(node.left);
                }
                
                if(node.right != null){
                    queue.offer(node.right);
                }
                
            }

            if(l % 2 == 0){
                Collections.reverse(arrList);
            }

            ArrayList<Integer> innerList = new ArrayList<>();

            for(int i = 0; i < arrList.size(); i++){
                innerList.add(arrList.get(i).val);
                
            }

            l++;
        
            result.add(innerList);    
        }
        
        
    }

    
}