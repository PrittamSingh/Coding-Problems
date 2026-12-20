import java.util.ArrayDeque;
import java.util.Deque;

public class dec20_26 {
    static int n;
    public static long subArrayRanges(int[] nums) {
        // int n = nums.length;
        // long ans = 0;
        // for(int i = 0 ; i < n ; i++){
        //     int largest = nums[i];
        //     int smallest = nums[i];
        //     for(int j = i ; j < n ; j++){
        //         largest = Math.max(largest, nums[j]);
        //         smallest = Math.min(smallest, nums[j]);
        //         ans += largest - smallest;
        //     }
        // }
        // return ans;



        n = nums.length;
        return sumSubarrayMax(nums) - sumSubarrayMin(nums);
    }
    public static long sumSubarrayMax(int[] arr){
        int[] NGL = getNGL(arr);
        int[] NGR = getNGR(arr);
        long sum = 0;
        for(int i = 0 ; i < n ; i++){
            long left = i - NGL[i];
            long right = NGR[i] - i;
            sum += (long) left * right * arr[i];
        }
        return sum;
    }
    public static long sumSubarrayMin(int[] arr){
        int[] NSL = getNSL(arr);
        int[] NSR = getNSR(arr);
        long sum = 0;
        for(int i = 0 ; i < n ; i++){
            long left = i - NSL[i];
            long right = NSR[i] - i;
            sum += (long) left * right * arr[i];
        }
        return sum;
    }
    public static int[] getNSL(int[] arr){
        int[] res = new int[n];
        Deque<Integer> deque = new ArrayDeque<>();
        for(int i = 0 ; i < n ; i++){
            while(!deque.isEmpty() && arr[deque.peek()] > arr[i]){
                deque.pop();
            }
            res[i] = deque.isEmpty() ? -1 : deque.peek();
            deque.push(i);
        }
        return res;
    }
    public static int[] getNSR(int[] arr){
        int[] res = new int[n];
        Deque<Integer> deque = new ArrayDeque<>();
        for(int i = n - 1 ; i >= 0 ; i--){
            while(!deque.isEmpty() && arr[deque.peek()] >= arr[i]){
                deque.pop();
            }
            res[i] = deque.isEmpty() ? n : deque.peek();
            deque.push(i);
        }
        return res;
    }
    public static int[] getNGL(int[] arr){
        int[] res = new int[n];
        Deque<Integer> deque = new ArrayDeque<>();
        for(int i = 0 ; i < n ; i++){
            while(!deque.isEmpty() && arr[deque.peek()] < arr[i]){
                deque.pop();
            }
            res[i] = deque.isEmpty() ? -1 : deque.peek();
            deque.push(i);
        }
        return res;
    }
    public static int[] getNGR(int[] arr){
        int[] res = new int[n];
        Deque<Integer> deque = new ArrayDeque<>();
        for(int i = n - 1 ; i >= 0 ; i--){
            while(!deque.isEmpty() && arr[deque.peek()] <= arr[i]){
                deque.pop();
            }
            res[i] = deque.isEmpty() ? n : deque.peek();
            deque.push(i);
        }
        return res;
    }
    public static void main(String[] args) {
        int[] nums = {1,2,3};
        System.out.println(subArrayRanges(nums));
    }
}
