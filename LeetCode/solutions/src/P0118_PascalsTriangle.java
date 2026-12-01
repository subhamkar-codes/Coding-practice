
import java.util.*;

class Solution118 {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();
        for (int i = 0; i < numRows; i++) {
            ArrayList<Integer> row = new ArrayList<>();
            row.add(1);
            if (!triangle.isEmpty()){
                List<Integer> previous = triangle.get(triangle.size() - 1);
                for (int j = 1; j < previous.size(); j++) {
                    row.add(previous.get(j - 1) + previous.get(j));
                }
                row.add(1);

            }
            triangle.add(row);

        }


        return triangle;
    }
}

public class P0118_PascalsTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int numRows = sc.nextInt();

        Solution118 sol = new Solution118();

        List<List<Integer>> result = sol.generate(numRows);

        System.out.println("Pascal's Triangle:");

        for (List<Integer> row : result) {
            System.out.println(row);
        }

        sc.close();
    }
}
