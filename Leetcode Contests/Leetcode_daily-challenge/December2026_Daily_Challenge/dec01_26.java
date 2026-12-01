public class dec01_26 {
    public static long ab, bc, ac, abc;
    public static int nthUglyNumber(int n, int a, int b, int c) {
        ab = lcm(a, b);
        bc = lcm(b, c);
        ac = lcm(a, c);
        abc = lcm(ab, c);
        long l = 1, r = 2_000_000_000L, result = r;
        while(l <= r){
            long mid = l + (r - l) / 2;
            if(count(mid, a, b, c) >= n){
                result = mid;
                r = mid - 1;
            }
            else{
                l = mid + 1;
            }
        }
        return (int) result;
    }
    public static long gcd(long a, long b){
        while(b != 0){
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    public static long lcm(long a, long b){
        return a / gcd(a, b) * b;
    }
    public static long count(long x, long a, long b, long c) {
        long cnt = x / a + x / b + x / c;
        cnt -= x / ab;
        cnt -= x / bc;
        cnt -= x / ac;
        cnt += x / abc;
        return cnt;
    }
    public static void main(String[] args) {
        int n = 3, a = 2, b = 3, c = 5;
        System.out.println(nthUglyNumber(n, a, b, c));
    }
}
