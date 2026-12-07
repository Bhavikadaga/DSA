public class SmallestDivisor340 {
    public int smallestPossible(int[] nums, int threshold){
        // // brute force
        // int max = 0;
        // for(int i = 0; i < nums.length; i++){
        //     max = Math.max(max, nums[i]);
        // }
        // for(int divisor = 1; divisor <= max; divisor++){
        //     int sum = 0;
        //     for(int i = 0; i < nums.length; i++){
        //         sum += (nums[i] + divisor - 1) / divisor;
        //     }
        //     if(sum <= threshold){
        //         return divisor;
        //     }
        // }
        // return -1;


        // optimal
        int max = 0;
        for(int i = 0; i < nums.length; i++){
            max = Math.max(max, nums[i]);
        }
        int low = 1;
        int high = max; 
        int ans = max;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int sum = 0;
            for(int i = 0; i < nums.length; i++){
                sum += (nums[i] + mid - 1) / mid;
            }
            if(sum <= threshold){
                ans = mid;
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        return ans;
    }    
    public static void main(String[] args) {
        SmallestDivisor340 sol = new SmallestDivisor340();
        int[] nums = {1, 2, 3, 4, 5};
        System.out.println(sol.smallestPossible(nums, 8));
    }
}
