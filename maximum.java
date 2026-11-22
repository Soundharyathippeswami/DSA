
import java.util.Arrays;

class Solution {
    public int[] maxSubArray(int[] arr) {

        if (arr == null || arr.length == 0) {
            return new int[0];
        }

        int n = arr.length;
        int maxSum = arr[0];
        int start = 0;
        int end = 0;

        for (int i = 0; i < n; i++) {

            int sum = 0;

            for (int j = i; j < n; j++) {

                sum += arr[j];

                if (sum > maxSum) {
                    maxSum = sum;
                    start = i;
                    end = j;
                }
            }
        }

        int[] result = new int[end - start + 1];

        for (int i = 0; i < result.length; i++) {
            result[i] = arr[start + i];
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr = {-2, 3, 4, -1};

        Solution s = new Solution();
        int[] result = s.maxSubArray(arr);

        System.out.println(Arrays.toString(result));
    }
}
