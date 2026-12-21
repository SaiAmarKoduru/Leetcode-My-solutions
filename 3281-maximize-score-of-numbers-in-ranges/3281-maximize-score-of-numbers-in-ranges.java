
import java.util.Arrays;

class Solution {
    public int maxPossibleScore(int[] start, int d) {

        Arrays.sort(start);

        long low = 0;
        long high = (long) start[start.length - 1] + d
                    - start[0];

        long ans = 0;

        while (low <= high) {
            long mid = low + (high - low) / 2;

            if (canChoose(start, d, mid)) {
                ans = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return (int) ans;
    }

    private boolean canChoose(int[] start, int d, long distance) {

        long previous = start[0];

        for (int i = 1; i < start.length; i++) {

            long current = Math.max(
                (long) start[i],
                previous + distance
            );

            if (current > (long) start[i] + d) {
                return false;
            }

            previous = current;
        }

        return true;
    }
}
