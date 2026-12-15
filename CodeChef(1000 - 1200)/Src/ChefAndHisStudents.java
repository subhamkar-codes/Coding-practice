import java.util.Scanner;

public class ChefAndHisStudents {
       public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {

            String s = sc.next();
            int counter = 0;
            for (int j = 0; j < s.length() - 1; j++) {
                if (s.charAt(j) == '<'){
                    if (s.charAt(j+1) == '>'){
                        counter++;
                    }
                }
            }
                System.out.println(counter);
        }
    }
}
