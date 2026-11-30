
import java.util.Scanner;

class TreeNode112 {
    int val;
    TreeNode112 left;
    TreeNode112 right;

    TreeNode112(int val) {
        this.val = val;
    }
}

class Solution112 {
    public boolean hasPathSum(TreeNode112 root, int targetSum) {
       if (root == null){
           return false;
       }
       else {
           targetSum = targetSum -  root.val;
            if (root.left == null && root.right == null){
                if (targetSum == 0){
                    return true;
                }
                else {
                    return false;
                }
            }

       }


        return hasPathSum(root.right,targetSum)|| hasPathSum(root.left,targetSum);
    }
}

public class P0112_PathSum {
    static Scanner sc = new Scanner(System.in);

    static TreeNode112 buildTree() {
        int value = sc.nextInt();

        if (value == -1) {
            return null;
        }

        TreeNode112 root = new TreeNode112(value);
        root.left = buildTree();
        root.right = buildTree();

        return root;
    }

    public static void main(String[] args) {
        System.out.println("Enter preorder values (-1 for null):");
        TreeNode112 root = buildTree();

        System.out.println("Enter target sum:");
        int targetSum = sc.nextInt();

        Solution112 sol = new Solution112();

        System.out.println("Has Path Sum: " +
                sol.hasPathSum(root, targetSum));

        sc.close();
    }
}
