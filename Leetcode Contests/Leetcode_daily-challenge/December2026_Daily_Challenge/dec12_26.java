import java.util.Arrays;

public class dec12_26 {
    public static long maxProduct(int[] nums) {
        Arrays.sort(nums);
        long case1 = Math.abs((long)nums[0] * nums[nums.length - 1]);
        System.out.println(case1);
        long case2 = Math.abs((long)nums[0] * nums[1]);
        System.out.println(case2);
        long case3 = Math.abs((long)nums[nums.length - 1] * nums[nums.length - 2]);
        System.out.println(case3);
        long ans = Math.max(case1, Math.max(case2, case3));
        return ans * 100000;
    }
    public static void main(String[] args) {
        int[] nums = {-5,7,0};
        System.out.println(maxProduct(nums));
    }
}
