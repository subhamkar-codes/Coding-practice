import java.util.*;

class TreeNode257 {
    int val;
    TreeNode257 left;
    TreeNode257 right;

    TreeNode257() {}

    TreeNode257(int val) {
        this.val = val;
    }

    TreeNode257(int val, TreeNode257 left, TreeNode257 right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class Solution257 {
    public List<String> binaryTreePaths(TreeNode257 root) {
            List<String> result = new ArrayList<>();
            StringBuilder path = new StringBuilder();
        preOrderTraversal(root,result,path);

        return result;
    }

    private void preOrderTraversal(TreeNode257 root , List<String> result ,  StringBuilder path){
        int prevLength = path.length();
        if (root == null){
            return;
        }else {
            if (prevLength == 0 ){
            path.append(root.val);
            }
            else {
                path.append("->");
                path.append(root.val);
            }
            if (root.left == null && root.right == null){
                result.add(path.toString());
                path.setLength(prevLength);
            }
            else {
                preOrderTraversal(root.left, result, path);
                preOrderTraversal(root.right, result, path);
                path.setLength(prevLength);
            }
        }
    }
}

public class P0257_BinaryTreePaths {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        TreeNode257 root = null;

        if (sc.hasNext()) {
            String value = sc.next();

            if (!value.equals("N")) {
                root = new TreeNode257(Integer.parseInt(value));

                Queue<TreeNode257> queue = new LinkedList<>();
                queue.offer(root);

                while (!queue.isEmpty() && sc.hasNext()) {
                    TreeNode257 current = queue.poll();

                    String left = sc.next();
                    if (!left.equals("N")) {
                        current.left = new TreeNode257(Integer.parseInt(left));
                        queue.offer(current.left);
                    }

                    if (sc.hasNext()) {
                        String right = sc.next();

                        if (!right.equals("N")) {
                            current.right = new TreeNode257(Integer.parseInt(right));
                            queue.offer(current.right);
                        }
                    }
                }
            }
        }

        Solution257 solution = new Solution257();
        List<String> paths = solution.binaryTreePaths(root);

        System.out.println(paths);

        sc.close();
    }
}