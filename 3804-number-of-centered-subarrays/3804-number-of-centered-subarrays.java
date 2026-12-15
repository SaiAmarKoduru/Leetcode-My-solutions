
import java.util.*;

class Solution {
    public int centeredSubarrays(int[] nums) {
        int n = nums.length;
        int count = 0;

        for (int i = 0; i < n; i++) {
            long sum = 0;
            HashSet<Long> set = new HashSet<>();

            for (int j = i; j < n; j++) {
                sum += nums[j];
                set.add((long) nums[j]);

                if (set.contains(sum)) {
                    count++;
                }
            }
        }

        return count;
    }
}
