import java.util.Arrays;

public class FirstLast {

    public int[] searchRange(int[] nums, int target) {
        int first = findFirst(nums, target);
        int last = findLast(nums, target);

        return new int[]{first, last};
    }
    // public int[] searchRange(int[] nums, int target) {
    //     int first = findFirst(nums, target);
    //     int last = findLast(nums, target);
    //     return new int[]{first, last};
    // }

    private int findFirst(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        int ans = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] == target) {
                ans = mid;
                high = mid - 1;
            }
            else if (nums[mid] < target) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

        return ans;
    }
    // private int findFirst(int[] nums, int target){
    //     int high = nums.length - 1;
    //     int low = 0;
    //     int ans = -1;
    //     while(low <= high){
    //         int mid = low + (high - low) / 2;
    //         if(nums[mid] == target){
    //             ans = mid;
    //             high = mid - 1;
    //         }else if(nums[mid] < target){
    //             low = mid + 1;
    //         }else{
    //             high = mid - 1;
    //         }
    //     }
    //     return ans;
    // }

    private int findLast(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        int ans = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] == target) {
                ans = mid;
                low = mid + 1;
            }
            else if (nums[mid] < target) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

        return ans;
    }

    // private int findLast(int[] nums, int target){
    //     int low = 0;
    //     int high = nums.length - 1;
    //     int ans = -1;
    //     while(low <= high){
    //         int mid = low + (high - low) / 2;
    //         if(nums[mid] == target){
    //             ans = mid;
    //             low = mid + 1;
    //         }else if(nums[mid] < target){
    //             low = mid + 1;
    //         }else{
    //             high = mid - 1;
    //         }
    //     }
    //     return ans;
    // } 

    public static void main(String[] args) {

        int[] nums = {5, 7, 7, 8, 8, 10};
        int target = 8;

        FirstLast sol = new FirstLast();

        int[] ans = sol.searchRange(nums, target);

        System.out.println(Arrays.toString(ans));
    }
}