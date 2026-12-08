public class Bouquets354 {
    public int mindays(int[] nums, int m, int k){
        // // brute force
        // int n = nums.length;
        // if((long) m * k > n){
        //     return -1;                         
        // }
        // int min = Integer.MAX_VALUE;
        // int max = Integer.MIN_VALUE;
        // for(int i = 0; i < n; i++){
        //     min = Math.min(min, nums[i]);
        //     max = Math.max(max, nums[i]);
        // }
        // for(int day = min; day <= max; day++){
        //     int count = 0;
        //     int bouquet = 0;
        //     for(int i = 0; i < n; i++){
        //         if(nums[i] <= day){
        //             count++;
        //             if(count == k){
        //                 bouquet++;
        //                 count = 0;
        //             }
        //         }else{
        //             count = 0;
        //         }
        //     }
        //     if(bouquet >= m){
        //         return day;
        //     }
        // }
        // return -1;
        // // tc = O(n*(max-min+1))


        // optimal
        int n = nums.length;
        if((long) m * k > n){
           return -1;
        }
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        for(int i = 0; i < n; i++){
           low = Math.min(low, nums[i]);
           high = Math.max(high, nums[i]);
        }
        while(low <= high){
           int mid = low + (high - low) / 2;
           if(possible(nums, mid, m, k)){
               high = mid - 1;
            }else{
               low = mid + 1;
            }
        } 
        return low;
        // tc = O(n log(max-min+1))
    }
    public boolean possible(int[] nums, int day, int m, int k){
        int count = 0;
        int bouquets = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] <= day){
                count++;
                if(count == k){
                    bouquets++;
                    count = 0;
                }
            }else{
                count = 0;
            }
            if(bouquets >= m){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Bouquets354 bouquets = new Bouquets354();
        int[] nums = {7, 7, 7, 7, 13, 11, 12, 7};
        System.out.println(bouquets.mindays(nums, 2, 3));
    }
}
