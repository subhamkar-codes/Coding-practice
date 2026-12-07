import java.util.*;

class TreeNode144 {
    int val;
    TreeNode144 left;
    TreeNode144 right;

    TreeNode144(int val) {
        this.val = val;
    }
}

class Solution144 {
    public List<Integer> preorderTraversal(TreeNode144 root) {
        ArrayList<Integer>values = new ArrayList<>();

        preorderTraversal(root, values);
         return values;


    }

    private void preorderTraversal(TreeNode144 root, ArrayList<Integer> values) {
        if (root ==  null){
            return;
        }
        values.add(root.val);
        preorderTraversal(root.left,values);
        preorderTraversal(root.right, values);
    }

}

public class P0144_BinaryTreePreorderTraversal {

    static TreeNode144 buildTree(String[] values) {
        if (values.length == 0 || values[0].equals("null")) {
            return null;
        }

        TreeNode144 root = new TreeNode144(Integer.parseInt(values[0]));
        Queue<TreeNode144> queue = new LinkedList<>();
        queue.offer(root);

        int i = 1;

        while (!queue.isEmpty() && i < values.length) {
            TreeNode144 current = queue.poll();

            if (i < values.length && !values[i].equals("null")) {
                current.left = new TreeNode144(Integer.parseInt(values[i]));
                queue.offer(current.left);
            }
            i++;

            if (i < values.length && !values[i].equals("null")) {
                current.right = new TreeNode144(Integer.parseInt(values[i]));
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
        System.out.println("Example: 1 null 2 3");

        String[] values = sc.nextLine().trim().split("\\s+");

        TreeNode144 root = buildTree(values);

        Solution144 sol = new Solution144();

        List<Integer> result = sol.preorderTraversal(root);

        System.out.println("Preorder Traversal: " + result);

        sc.close();
    }
}