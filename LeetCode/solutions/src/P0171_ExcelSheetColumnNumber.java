import java.util.Scanner;

class Solution171 {
    public int titleToNumber(String columnTitle) {
       int result = 0;
        for (int i = 0; i < columnTitle.length(); i++) {
            int value = columnTitle.charAt(i) - 'A' + 1;
            result = result*26 + value;
        }
        return result;
    }
}

public class P0171_ExcelSheetColumnNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Excel column title: ");
        String columnTitle = sc.nextLine();

        Solution171 sol = new Solution171();

        int result = sol.titleToNumber(columnTitle);

        System.out.println("Column Number: " + result);

        sc.close();
    }
}