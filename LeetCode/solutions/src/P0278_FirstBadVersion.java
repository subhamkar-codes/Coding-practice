
import java.util.Scanner;

class VersionControl {
    private final int firstBad;

    public VersionControl(int firstBad) {
        this.firstBad = firstBad;
    }

    public boolean isBadVersion(int version) {
        return version >= firstBad;
    }
}

class Solution278 extends VersionControl {

    public Solution278(int firstBad) {
        super(firstBad);
    }

    public int firstBadVersion(int n) {
        return binarySearch(1 , n);
    }

    private int binarySearch(int low , int high){
        while (low < high){
            int mid = low + (high - low) / 2;
            if (isBadVersion(mid)){
                high = mid;
            }
            else {
                low = mid+1;
            }

        }
        return low;
    }
}

public class P0278_FirstBadVersion {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total number of versions: ");
        int n = sc.nextInt();

        System.out.print("Enter first bad version: ");
        int firstBad = sc.nextInt();

        Solution278 solution = new Solution278(firstBad);

        int result = solution.firstBadVersion(n);

        System.out.println("First bad version: " + result);

        sc.close();
    }
}
