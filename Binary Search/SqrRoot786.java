public class SqrRoot786 {
    public int sqrRootNumb(int n){
        int low = 0;
        int high = n;
        int ans = 0;
        while(low <= high){
            int mid = low + (high - low) / 2;
            int sqr = mid * mid;
            if(mid * mid <= n){
                ans = mid;
                low = mid + 1;
            }else{
                high = mid - 1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        SqrRoot786 sqr = new SqrRoot786();
        System.out.println(sqr.sqrRootNumb(2147395599));
    }
}
