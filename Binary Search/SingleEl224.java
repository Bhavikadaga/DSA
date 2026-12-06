
class SingleEl224 {
    public int singleDuplicate(int[] nums) {
        // // Brute force
        // if (nums.length == 1) return nums[0];

        // for (int i = 0; i < nums.length; i++) {

        //     if (i == 0) {
        //         if (nums[i] != nums[i + 1]) {
        //             return nums[i];
        //         }

        //     } else if (i == nums.length - 1) {
        //         if (nums[i] != nums[i - 1]) {
        //             return nums[i];
        //         }

        //     } else {
        //         if (nums[i] != nums[i - 1] && nums[i] != nums[i + 1]) {
        //             return nums[i];
        //         }
        //     }
        // }
        // return -1;


        // optimal 
        int low = 0;
        int high = nums.length - 1;
        while(low < high){
            int mid = low + (high - low) / 2;
            if(mid % 2 != 0){
                mid--;
            }
            if(nums[mid] == nums[mid + 1]){
                low = mid + 2; 
            }else{
                high = mid;
            }
        }
        return nums[low]; 
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 2, 3, 3, 4, 4, 8, 8};

        SingleEl224 obj = new SingleEl224();
        System.out.println(obj.singleDuplicate(nums));
    }
}
