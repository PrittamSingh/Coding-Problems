import java.util.Arrays;

public class dec23_26 {
    public static long appealSum(String s) {
        // int n = s.length();
        // long ans = 0;
        // for(int i = 0 ; i < n ; i++){
        //     Set<Character> set = new HashSet<>();
        //     for(int j = i ; j < n ; j++){
        //         set.add(s.charAt(j));
        //         ans += set.size();
        //     }
        // }
        // return ans;


        int n = s.length();
        int[] last = new int[26];
        Arrays.fill(last, -1);
        long ans = 0;
        for(int i = 0 ; i < n ; i++){
            int ch = s.charAt(i) - 'a';
            long leftStart = i - last[ch];
            long rightEnd = n - i;
            ans += leftStart * rightEnd;
            last[ch] = i;
        }
        return ans;
    }
    public static void main(String[] args) {
        String s = "abbca";
        System.out.println(appealSum(s));
    }
}
