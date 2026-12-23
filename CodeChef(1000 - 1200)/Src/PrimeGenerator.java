
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class PrimeGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int limit = 31623;

        // Base sieve array
        boolean[] basePrime = new boolean[limit + 1];
        Arrays.fill(basePrime, true);

        basePrime[0] = false;
        basePrime[1] = false;

        ArrayList<Integer> primes = new ArrayList<>();

        // Ordinary Sieve
        for (int p = 2; p * p <= limit; p++) {
            if (basePrime[p]) {
                for (int i = p * p; i <= limit; i += p) {
                    basePrime[i] = false;
                }
            }
        }

        // Extract base primes
        int i = 2;

        while (i <= limit) {
            if (basePrime[i]) {
                primes.add(i);
            }
            i++;
        }

        // Test cases
        int t = sc.nextInt();

        for (int k = 0; k < t; k++) {
            int m = sc.nextInt();
            int n = sc.nextInt();

            boolean[] arr = new boolean[n - m + 1];
            Arrays.fill(arr, true);

            // 1 is not prime
            if (m == 1) {
                arr[0] = false;
            }

            // Segmented Sieve
            for (int j = 0; j < primes.size(); j++) {

                int p = primes.get(j);

                long remainder = m % p;
                long adjustment = (p - remainder) % p;

                long firstMultiple = m + adjustment;

                long first = Math.max(
                        firstMultiple,
                        (long) p * p
                );

                // Mark multiples as composite
                for (long x = first; x <= n; x += p) {
                    int index = (int) (x - m);
                    arr[index] = false;
                }
            }

            // Print primes
            if (i > 0) {
                System.out.println();
            }

            for (int j = 0; j < arr.length; j++) {
                if (arr[j]) {
                    System.out.println(m + j);
                }
            }
        }

        sc.close();
    }
}
