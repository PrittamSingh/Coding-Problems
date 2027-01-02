public class jan02_27 {
    public static int secondHighest(String s) {
        int largest = -1;
        int sndLargest = -1;
        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                int digit = ch - '0';
                if(digit > largest){
                    sndLargest = largest;
                    largest = digit;
                }
                else if(digit != largest && digit > sndLargest){
                    sndLargest = digit;
                }
            }
        }
        return sndLargest;
    }
    public static void main(String[] args) {
        String s = "dfa12321afd";
        System.out.println(secondHighest(s));
    }
}
