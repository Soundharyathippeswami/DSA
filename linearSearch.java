public class linearSearch 
{
    

    
    public static void linearSearch1(int[] nums, int key) {
        if (nums == null || nums.length == 0) {
            System.out.println("Invalid array");
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == key) {
                System.out.println("Element found at index: " + i);
                return;
            }
        }

        System.out.println("Key not found");
    }

   
    public static boolean linearSearch2(int[] nums, int key) {
        if (nums == null || nums.length == 0) {
            return false;
        }

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == key) {
                return true;
            }
        }

        return false;
    }

    
    public static int linearSearch3(int[] nums, int key) {
        if (nums == null || nums.length == 0) {
            return -1;
        }

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == key) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {20, 30, 40, 50, 60};
        int key = 400;

        // Calling Format 1
        System.out.println("Format 1:");
        linearSearch1(nums, key);

        // Calling Format 2
        System.out.println("\nFormat 2:");
        boolean found = linearSearch2(nums, key);
        System.out.println(found ? "Key found" : "Key not found");

        // Calling Format 3
        System.out.println("\nFormat 3:");
        int index = linearSearch3(nums, key);

        if (index != -1) {
            System.out.println("Element found at index: " + index);
        } else {
            System.out.println("Key not found");
        }
    }
}