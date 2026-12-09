
import java.util.*;

class Solution168 {
    public String convertToTitle(int columnNumber) {
      StringBuilder sb = new StringBuilder();
      while (columnNumber > 0){
          columnNumber -= 1;
          int remainder = columnNumber % 26;
          char c = (char)('A'+ remainder);
          sb.append(c);
          columnNumber /= 26;
      }
      sb.reverse();
        return sb.toString();
    }
}

public class P0168_ExcelSheetColumnTitle {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter column number: ");
        int columnNumber = sc.nextInt();

        Solution168 solution = new Solution168();

        String result = solution.convertToTitle(columnNumber);

        System.out.println("Column title: " + result);


        sc.close();
    }
}
