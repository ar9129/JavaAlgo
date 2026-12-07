package greedy;

import java.util.Scanner;

/*
 * Problem: Minimum Number of Food Buckets with Range K (Variation)
 * Pattern: Greedy + Frontier Jump + Nearest Valid Index Precomputation
 *
 * Core Intuition:
 * - Hamster at index i can be fed by a bucket at index j if |i - j| <= k (i.e., j in [i - k, i + k]).
 * - To maximize future coverage, always place a bucket at the RIGHTMOST available '.'
 *   within [max(0, i - k), min(n - 1, i + k)].
 * - Precompute lastEmpty[x] = rightmost '.' at or before index x in O(n) time so finding
 *   the rightmost valid bucket spot takes O(1) time.
 * - Once a bucket is placed at bucketPos, it covers up to index (bucketPos + k), so the
 *   next potentially uncovered index is (bucketPos + k + 1).
 *
 * Tricky Edge Cases:
 * - k = 0: bucket can only cover its own index, which is impossible since buckets go on '.'.
 * - No '.' in range or all '.' are < i - k: return -1.
 * - k >= n: clamp bounds using Math.max(0, i - k) and Math.min(n - 1, i + k).
 * - String with only '.' (no 'H'): returns 0.
 *
 * Complexity:
 * - Time Complexity: O(n)
 * - Space Complexity: O(n) for lastEmpty array
 */
public class MinimumFoodBucketsRangeK {

    public static int minBucketsWithRangeK(String hamsters, int k) {
        int n = hamsters.length();

        // Precompute rightmost '.' at or before each index x
        int[] lastEmpty = new int[n];
        int recentDot = -1;
        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == '.') {
                recentDot = i;
            }
            lastEmpty[i] = recentDot;
        }

        int buckets = 0;
        int i = 0;

        while (i < n) {
            if (hamsters.charAt(i) == 'H') {
                int minReach = Math.max(0, i - k);
                int maxReach = Math.min(n - 1, i + k);

                int bucketPos = lastEmpty[maxReach];
                if (bucketPos == -1 || bucketPos < minReach) {
                    return -1;
                }

                buckets++;
                // Bucket at bucketPos covers up to (bucketPos + k)
                i = bucketPos + k + 1;
            } else {
                i++;
            }
        }

        return buckets;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (sc.hasNextInt() && sc.hasNext()) {
            int k = sc.nextInt();
            String hamsters = sc.next();
            System.out.println(minBucketsWithRangeK(hamsters, k));
        }

        sc.close();
    }
}
