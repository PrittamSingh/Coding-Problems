public class dec27_26 {
    public static String trafficSignal(int timer) {
        if(timer == 0){
            return "Green";
        }
        else if(timer == 30){
            return "Orange";
        }
        else if(timer <= 90 && timer > 30){
            return "Red";
        }
        return "Invalid";
    }
    public static void main(String[] args) {
        int timer = 60;
        System.out.println(trafficSignal(timer));
    }
}
