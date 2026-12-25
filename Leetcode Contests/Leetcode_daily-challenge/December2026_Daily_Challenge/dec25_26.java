public class dec25_26 {
    public static int flipLights(int n, int presses) {
        n = Math.min(n, 3);
        if(presses == 0)
            return 1;
        if(presses == 1){
            int[] arr = {2, 3, 4};
            return arr[n - 1];
        }
        if(presses == 2){
            int[] arr = {2, 4, 7};
            return arr[n - 1];
        }
        int[] arr = {2, 4, 8};
        return arr[n - 1];
    }
    public static void main(String[] args) {
        int n = 1, presses = 1;
        System.out.println(flipLights(n, presses));
    }
}
