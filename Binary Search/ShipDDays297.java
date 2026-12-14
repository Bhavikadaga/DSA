public class ShipDDays297 {
    public int shipdays297(int[] weights, int days){
        int low = 0;
        int high = 0;
        for(int i = 0; i < weights.length; i++){
            low = Math.min(low, weights[i]);
            high += weights[i];
        }
        while(low <= high){
            int mid = low + (high - low) / 2;
            if(possible(weights, mid, days)){
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        return low;
    }
    public boolean possible(int[] weights, int capacity, int days){
        int load = 0;
        int day = 1;
        for(int i = 0; i < weights.length; i++){
            if(load + weights[i] <= capacity){
                load += weights[i];
            }else{
                day++;
                load = weights[i];
            }
        }
        return day <= days;
    }
    public static void main(String[] args){
        ShipDDays297 sol = new ShipDDays297();
        int[] weights = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int days = 5;
        System.out.println(sol.shipdays297(weights, days));
    }
}