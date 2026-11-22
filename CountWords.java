
import java.util.Scanner;

class Main {

    static int findDuplicate(int[] nums) {

        if (nums == null || nums.length < 2) {
            return -1;
        }

        int n = nums.length;

        for (int x : nums) {
            if (x < 1 || x >= n) {
                return -1;
            }
        }

        int slow = nums[0];
        int fast = nums[0];

        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        slow = nums[0];

        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }

        return slow;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        System.out.println(findDuplicate(nums));

        sc.close();
    }
}

