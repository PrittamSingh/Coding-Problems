import java.util.Arrays;

public class dec22_26 {
    public static int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(char ch : s.toCharArray()){
            freq[ch - 'a']++;
        }
        Arrays.sort(freq);
        int ans = 0;
        for(int i = 25 ; i >= 0 ; i--){
            if(k > 0){
                k--;
                continue;
            }
            else{
                ans += freq[i];
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        String s = "abc";
        int k = 2;
        System.out.println(minDeletion(s, k));
    }
}
