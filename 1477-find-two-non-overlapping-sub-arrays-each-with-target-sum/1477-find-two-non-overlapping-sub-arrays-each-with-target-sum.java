class Solution {
    public int minSumOfLengths(int[] arr, int target) {
        int n = arr.length;
        int INF = 1000000000;

        int[] left = new int[n];

        int sum = 0;
        int start = 0;
        int best = INF;

        
        for (int end = 0; end < n; end++) {
            sum += arr[end];

            while (sum > target) {
                sum -= arr[start];
                start++;
            }

            if (sum == target) {
                best = Math.min(best, end - start + 1);
            }

            left[end] = best;
        }

        
        sum = 0;
        start = 0;

        int answer = INF;

        for (int end = 0; end < n; end++) {
            sum += arr[end];

            while (sum > target) {
                sum -= arr[start];
                start++;
            }

            if (sum == target) {
                int len = end - start + 1;

            
                if (start > 0 && left[start - 1] != INF) {
                    answer = Math.min(
                        answer,
                        len + left[start - 1]
                    );
                }
            }
        }

        return answer == INF ? -1 : answer;
    }
}