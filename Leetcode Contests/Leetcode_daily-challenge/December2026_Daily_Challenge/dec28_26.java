public class dec28_26 {
    public static int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for(int i = 0 ; i < n ; i++){
            if(lights[i] > 0){
                int v = lights[i];
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }
        int ans = 0;
        int curr = 0;
        int darkLen = 0;
        for(int i = 0 ; i < n ; i++){
            curr += diff[i];
            if(curr == 0){
                darkLen++;
            }
            else{
                ans += (darkLen + 2) / 3;
                darkLen = 0;
            }
        }
        ans += (darkLen + 2) / 3;
        return ans;
    }
    public static void main(String[] args) {
        int[] lights = {0,0,0,0};
        System.out.println(minLights(lights));
    }
}
