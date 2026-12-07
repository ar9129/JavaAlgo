package greedy;

import java.util.Scanner;

/*
 * सवाल: Range K Food Buckets (कम से कम कितने buckets चाहिए?)
 * पैटर्न: Greedy + सबसे दाएँ वाली खाली जगह (Rightmost '.') + सीधा आगे कूदना
 *
 * दिमाग में रखने वाली मुख्य बात:
 * - किसी hamster (index i) को खाना i - k से i + k के बीच रखी bucket से मिल सकता है।
 * - लालच (Greedy) यह है कि bucket को जितना हो सके उतना RIGHT (आगे) रखो,
 *   ताकि आगे आने वाले hamsters भी उसी एक bucket से कवर हो जाएं।
 * - बार-बार लूप चलाकर '.' ढूँढने के बजाय, पहले ही lastEmpty array में हर जगह के
 *   लिए "सबसे पास का पिछला '.'" सेव कर लिया ताकि O(1) में मिल जाए।
 * - जहाँ bucket रखी (bucketPos), वहाँ से वो (bucketPos + k) तक कवर करेगी।
 *   तो अगला चेक करने वाला index सीधा (bucketPos + k + 1) होगा—बीच का टाइम बचेगा!
 *
 * कहाँ फँस सकते हैं (Edge Cases):
 * - k = 0 हो: bucket सिर्फ अपनी जगह कवर कर पाएगी, जो संभव नहीं है।
 * - रेंज में '.' ही न मिले या मिले भी तो (i - k) से पीछे हो: सीधा -1।
 * - k बड़ा हो: min/max से array के बाहर (0 से n - 1 के बाहर) जाने से बचाना है।
 * - कोई 'H' ही न हो: 0 buckets।
 *
 * Time: O(n) | Space: O(n)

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
