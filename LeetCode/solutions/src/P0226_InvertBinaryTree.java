
import java.util.*;

class TreeNode226 {
    int val;
    TreeNode226 left;
    TreeNode226 right;

    TreeNode226() {}

    TreeNode226(int val) {
        this.val = val;
    }

    TreeNode226(int val, TreeNode226 left, TreeNode226 right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class Solution226 {
    public TreeNode226 invertTree(TreeNode226 root) {
        preOrderTraversal(root);
        return root;
    }
    private void preOrderTraversal(TreeNode226 root){
        if (root == null){
            return;
        }
        else {

            TreeNode226 temp = root.left;
            root.left = root.right;
            root.right = temp;

            preOrderTraversal(root.left);
            preOrderTraversal(root.right);
        }
    }
}

public class P0226_InvertBinaryTree {

    public static TreeNode226 buildTree(String[] values) {
        if (values.length == 0 || values[0].equals("N")) {
            return null;
        }

        TreeNode226 root = new TreeNode226(Integer.parseInt(values[0]));
        Queue<TreeNode226> queue = new LinkedList<>();
        queue.offer(root);

        int i = 1;

        while (!queue.isEmpty() && i < values.length) {
            TreeNode226 current = queue.poll();

            if (i < values.length && !values[i].equals("N")) {
                current.left = new TreeNode226(Integer.parseInt(values[i]));
                queue.offer(current.left);
            }
            i++;

            if (i < values.length && !values[i].equals("N")) {
                current.right = new TreeNode226(Integer.parseInt(values[i]));
                queue.offer(current.right);
            }
            i++;
        }

        return root;
    }

    public static void printTree(TreeNode226 root) {
        if (root == null) {
            System.out.println("Empty tree");
            return;
        }

        Queue<TreeNode226> queue = new LinkedList<>();
        List<String> result = new ArrayList<>();

        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode226 current = queue.poll();

            if (current == null) {
                result.add("N");
                continue;
            }

            result.add(String.valueOf(current.val));
            queue.offer(current.left);
            queue.offer(current.right);
        }

        while (result.get(result.size() - 1).equals("N")) {
            result.remove(result.size() - 1);
        }

        System.out.println(result);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String[] values = new String[n];

        for (int i = 0; i < n; i++) {
            values[i] = sc.next();
        }

        TreeNode226 root = buildTree(values);

        Solution226 sol = new Solution226();
        TreeNode226 result = sol.invertTree(root);

        System.out.print("Result: ");
        printTree(result);

        sc.close();
    }
}
