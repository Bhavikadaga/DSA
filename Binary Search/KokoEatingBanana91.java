public class KokoEatingBanana91 {
    public int minEatingSpeed(int[] piles, int h) {
        int max = 0;
        for(int i = 0; i < piles.length; i++){
            max = Math.max(max, piles[i]);
        }
        int low = 1;
        int high = max;
        int ans = max;
        while(low <= high){
            int mid = low + (high - low) / 2;
            int totalHours = 0;
            for(int i = 0; i < piles.length; i++){
                totalHours += (piles[i] + mid - 1) / mid;
            }
            if(totalHours <= h){
                ans = mid;
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        KokoEatingBanana91 sol = new KokoEatingBanana91();
        int[] piles = {805306368,805306368,805306368};
        System.out.println(sol.minEatingSpeed(piles, 1000000000));
    }
}
