import java.util.Scanner;

public class TCSExamination {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int dragonDSA = sc.nextInt();
            int dragonTOC = sc.nextInt();
            int dm = sc.nextInt();

            int dragonSum = dragonDSA + dragonTOC + dm;

            int slothDSA = sc.nextInt();
            int slothTOC = sc.nextInt();
            dm = sc.nextInt();

            int slothSum = slothDSA + slothTOC  + dm;

            if (slothSum > dragonSum){
                System.out.println("Sloth");

            } else if (dragonSum > slothSum) {
                System.out.println("Dragon");
            }
            else {
                if (slothDSA > dragonDSA){
                    System.out.println("sloth");
                } else if (dragonDSA> slothDSA) {
                    System.out.println("Dragon");
                }
                else if (slothTOC > dragonTOC){
                    System.out.println("sloth");
                } else if (dragonTOC > slothTOC) {
                    System.out.println("Dragon");
                }
                else {
                    System.out.println("Tie");
                }
            }
        }
    }
}
