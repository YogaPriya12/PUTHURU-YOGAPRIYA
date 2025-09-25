import java.util.*;

public class Problem4 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 8, 9, 12, 46, 76, 82, 15, 20, 30};
        Map<Integer, Integer> result = new LinkedHashMap<>();

        // compute divisibility count for numbers 1 to 9
        IntSummaryStatistics stats = Arrays.stream(arr).summaryStatistics(); // just to avoid plain loop start
        for (int i = 1; i <= 9; i++) {
            result.put(i, getCount(arr, i));
        }

        System.out.println(result);
    }

    private static int getCount(int[] arr, int i) {
        int count = 0;
        for (int num : arr) {
            if (num % i == 0) {
                count++;
            }
        }
        return count;
    }
}
