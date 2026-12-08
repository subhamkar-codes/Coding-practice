import java.util.*;

class TreeNode145 {
    int val;
    TreeNode145 left;
    TreeNode145 right;

    TreeNode145(int val) {
        this.val = val;
    }
}

class Solution145 {
    public List<Integer> postorderTraversal(TreeNode145 root) {
        ArrayList<Integer>values = new ArrayList<>();

        postorderTraversal(root, values);
        return values;


    }

    private void postorderTraversal(TreeNode145 root, ArrayList<Integer> values) {
        if (root ==  null){
            return;
        }
        postorderTraversal(root.left,values);
        postorderTraversal(root.right, values);
        values.add(root.val);
    }

}

public class P0145_BinaryTreePostorderTraversal {

    static TreeNode145 buildTree(String[] values) {
        if (values.length == 0 || values[0].equals("null")) {
            return null;
        }

        TreeNode145 root = new TreeNode145(Integer.parseInt(values[0]));
        Queue<TreeNode145> queue = new LinkedList<>();
        queue.offer(root);

        int i = 1;

        while (!queue.isEmpty() && i < values.length) {
            TreeNode145 current = queue.poll();

            if (i < values.length && !values[i].equals("null")) {
                current.left = new TreeNode145(Integer.parseInt(values[i]));
                queue.offer(current.left);
            }
            i++;

            if (i < values.length && !values[i].equals("null")) {
                current.right = new TreeNode145(Integer.parseInt(values[i]));
                queue.offer(current.right);
            }
            i++;
        }

        return root;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter tree nodes in level order:");
        System.out.println("Use 'null' for missing nodes.");

        String[] values = sc.nextLine().trim().split("\\s+");

        TreeNode145 root = buildTree(values);

        Solution145 sol = new Solution145();

        List<Integer> result = sol.postorderTraversal(root);

        System.out.println("Postorder Traversal: " + result);

        sc.close();
    }
}