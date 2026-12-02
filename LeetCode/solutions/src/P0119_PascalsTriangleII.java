
import java.util.ArrayList;
import java.util.List;

class Solution119 {
    public List<Integer> getRow(int rowIndex) {
        ArrayList<Integer> row = new ArrayList<>();

        row.add(1);
        for (int i = 1; i < rowIndex+1; i++) {
            for (int j = i-1; j >= 1 ; j--) {
               row.set(j, row.get(j) + row.get(j - 1));
            }
            row.add(1);
        }

        return row;
    }
}

public class P0119_PascalsTriangleII {
    public static void main(String[] args) {

        Solution119 sol = new Solution119();

        int rowIndex = 4;

        List<Integer> result = sol.getRow(rowIndex);

        System.out.println(result);
    }
}
