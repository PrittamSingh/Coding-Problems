public class dec31_26 {
    public static int findCenter(int[][] edges) {
        if(edges[0][0] == edges[1][0]){
            return edges[0][0];
        }
        else if(edges[0][0] == edges[1][1]){
            return edges[0][0];
        }
        else if(edges[0][1] == edges[1][0]){
            return edges[0][1];
        }
        else{
            return edges[0][1];
        }
    }
    public static void main(String[] args) {
        int[][] edges = {{1,2},{2,3},{4,2}};
        System.out.println(findCenter(edges));
    }
}
