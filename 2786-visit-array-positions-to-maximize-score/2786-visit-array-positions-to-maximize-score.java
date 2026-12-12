class Solution {
    public long maxScore(int[] nums, int x) {
        long even = Long.MIN_VALUE / 2;
        long odd = Long.MIN_VALUE / 2;

        if (nums[0] % 2 == 0) {
            even = nums[0];
        } else {
            odd = nums[0];
        }

        for (int i = 1; i < nums.length; i++) {
            int num = nums[i];

            if (num % 2 == 0) {
                even = Math.max(even, odd - x) + num;
            } else {
                odd = Math.max(odd, even - x) + num;
            }
        }

        return Math.max(even, odd);
    }
}