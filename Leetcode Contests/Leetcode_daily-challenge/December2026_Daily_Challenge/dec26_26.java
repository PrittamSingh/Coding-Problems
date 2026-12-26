import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class dec26_26 {
    public static List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] switchON = new boolean[101];
        Arrays.fill(switchON, false);
        for(int bulb : bulbs){
            if(!switchON[bulb]){
                switchON[bulb] = true;
            }
            else{
                switchON[bulb] = false;
            }
        }
        List<Integer> res = new ArrayList<>();
        for(int i = 0 ; i < 101 ; i++){
            if(switchON[i]){
                res.add(i);
            }
        }
        return res;
    }
    public static void main(String[] args) {
        List<Integer> bulbs = new ArrayList<>();
        bulbs.add(10);
        bulbs.add(30);
        bulbs.add(20);
        bulbs.add(10);
        System.out.println(toggleLightBulbs(bulbs));
    }
}
