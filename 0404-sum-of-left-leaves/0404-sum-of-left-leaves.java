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

 /*
 // using queue
class Solution {
    public int sumOfLeftLeaves(TreeNode root) {
        Queue <TreeNode> queue = new LinkedList<>();
        if(root == null)
        {
            return 0;
        }

        int sum = 0;
        queue.add(root);

        while(!queue.isEmpty())
        {
            TreeNode node = queue.poll();
            if(node.left != null)
            {
                if(node.left.left == null && node.left.right == null)
                {
                    sum += node.left.val;
                }
                queue.add(node.left);
            }
            if(node.right != null)
            {
                queue.add(node.right);
            }
        }
        return sum;
    }
}
*/

//using dfs
class Solution
{
    int sum = 0;
    public int sumOfLeftLeaves(TreeNode root)
    {
        if(root == null)
        {
            return 0;
        }

        if(root.left != null && root.left.left == null && root.left.right == null)
        {
            sum += root.left.val;
        }
        sumOfLeftLeaves(root.left);
        sumOfLeftLeaves(root.right);
        return sum;
    }
}