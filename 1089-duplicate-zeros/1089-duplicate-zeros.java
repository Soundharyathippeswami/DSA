class Solution {
    public void duplicateZeros(int[] arr) {

        int zeros = 0;
        int n = arr.length;

        // Count the number of zeros
        for(int i = 0; i < n; i++) {
            if(arr[i] == 0) {
                zeros++;
            }
        }

        int left = n - 1;
        int right = n + zeros - 1;

        // Traverse backwards
        while(left < right) {

            // Copy only if the destination is within array bounds
            if(right < n) {
                arr[right] = arr[left];
            }

            // Duplicate zero
            if(arr[left] == 0) {
                right--;

                if(right < n) {
                    arr[right] = 0;
                }
            }

            left--;
            right--;
        }
    }
}