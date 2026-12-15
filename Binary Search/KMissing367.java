public class KMissing367 {
    public int kmissing(int[] nums, int k){
        int low = 0;
        int high = nums.length - 1;
        while(low <= high){
            int mid = low + (high - low) / 2;
            int missing = nums[mid] - (mid + 1);
            if(missing < k){
                low = mid + 1;
            }else{
                high = mid - 1;
            }
        }
        return low + k;
    }
    public static void main(String[] args){
        KMissing367 sol = new KMissing367();
        int[] nums = {2, 3, 5, 7, 10};
        int k = 5;
        System.out.println(sol.kmissing(nums, k));
    }
}
