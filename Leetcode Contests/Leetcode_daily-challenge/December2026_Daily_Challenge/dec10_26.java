import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class dec10_26 {
    public static int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0 ; i < nums.length ; i++){
            map.put(nums[i], i);
        }
        for(int[] ops : operations) {
            int num = ops[0];
            int idx = map.get(num);
            nums[idx] = ops[1];
            map.put(ops[1], idx);
        }
        return nums;
    }
    public static void main(String[] args) {
        int[] nums = {1,2,4,6};
        int[][] operations = {{1,3},{4,7},{6,1}};
        System.out.println(Arrays.toString(arrayChange(nums, operations)));
    }
}
