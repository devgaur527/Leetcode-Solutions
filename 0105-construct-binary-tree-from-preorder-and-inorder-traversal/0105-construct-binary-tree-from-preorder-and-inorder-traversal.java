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
    private int preIndex = 0;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        HashMap<Integer, Integer> inMap = new HashMap<>();

        for (int i = 0; i < inorder.length; i++) {
            inMap.put(inorder[i], i);
        }

        preIndex = 0;

        return buildTreeHelper(
            preorder, inorder, 0, inorder.length - 1, inMap
        );
    }

    private TreeNode buildTreeHelper(
        int[] preorder,
        int[] inorder,
        int inStart,
        int inEnd,
        HashMap<Integer, Integer> inMap
    ) {
        if (inStart > inEnd) {
            return null;
        }

        // Preorder: Root comes first
        int rootData = preorder[preIndex++];
        TreeNode root = new TreeNode(rootData);

        // Find root position in inorder
        int inIndex = inMap.get(rootData);

        // Build left subtree first
        root.left = buildTreeHelper(
            preorder, inorder, inStart, inIndex - 1, inMap
        );

        // Then build right subtree
        root.right = buildTreeHelper(
            preorder, inorder, inIndex + 1, inEnd, inMap
        );

        return root;
    }
}