
import java.util.Scanner;

class TreeNode111 {
    int val;
    TreeNode111 left;
    TreeNode111 right;

    TreeNode111(int val) {
        this.val = val;
    }
}

class Solution111 {
    public int minDepth(TreeNode111 root) {
        if (root == null){
            return 0;
        }
        if (root.left == null && root.right == null){
            return 1;
        }
        if (root.left == null ){
          return  minDepth(root.right)+1;
        }
        if (root.right == null){
           return minDepth(root.left)+1;
        }
        return 1+ Math.min(minDepth(root.left),minDepth(root.right));
    }
}

public class P0111_MinimumDepthOfBinaryTree {
    static Scanner sc = new Scanner(System.in);

    static TreeNode111 buildTree() {
        int value = sc.nextInt();

        if (value == -1) return null;

        TreeNode111 root = new TreeNode111(value);
        root.left = buildTree();
        root.right = buildTree();

        return root;
    }

    public static void main(String[] args) {
        System.out.println("Enter preorder values (-1 for null):");

        TreeNode111 root = buildTree();

        Solution111 sol = new Solution111();
        System.out.println("Minimum Depth: " + sol.minDepth(root));

        sc.close();
    }
}
