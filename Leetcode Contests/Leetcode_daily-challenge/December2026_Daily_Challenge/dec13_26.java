public class dec13_26 {
    public static String replaceDigits(String s) {
        StringBuilder res = new StringBuilder(s);
        if(s.length() <= 1){
            return s;
        }
        for(int i = 1 ; i < s.length() ; i += 2){
            char ch = s.charAt(i - 1);
            int digit = s.charAt(i) - '0';
            res.setCharAt(i, shift(ch, digit));
        }
        return res.toString();
    }
    public static char shift(char ch, int digit){
        return (char)(ch + digit);
    }
    public static void main(String[] args) {
        String s = "a1c1e1";
        System.out.println(replaceDigits(s));
    }
}
