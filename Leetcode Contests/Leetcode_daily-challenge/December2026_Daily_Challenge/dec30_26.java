import java.util.HashMap;
import java.util.Map;

public class dec30_26 {
    public static String kthDistinct(String[] arr, int k) {
        Map<String, Integer> map = new HashMap<>();
        for(String str : arr){
            map.put(str, map.getOrDefault(str, 0) + 1);
        }
        for(String str : arr){
            if(map.get(str) > 1){
                continue;
            }
            if(k == 1){
                return str;
            }
            else if(k <= 0){
                return "";
            }
            else{
                k--;
            }
        }
        return "";
    }
    public static void main(String[] args) {
        String[] arr = {"d","b","c","b","c","a"};
        int k = 2;
        System.out.println(kthDistinct(arr, k));
    }
}
