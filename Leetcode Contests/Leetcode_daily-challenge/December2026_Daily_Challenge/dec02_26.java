import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class dec02_26 {
    static int[] parent;
    static int[] rank;
    static int find(int x){
        if(x == parent[x])
            return x;
        return parent[x] = find(parent[x]);
    }
    static void Union(int x, int y) {
        int x_parent = find(x);
        int y_parent = find(y);
        if(x_parent == y_parent)
            return;
        if(rank[x_parent] > rank[y_parent]){
            parent[y_parent] = x_parent;
        }
        else if(rank[x_parent] < rank[y_parent]){
            parent[x_parent] = y_parent;
        }
        else{
            parent[x_parent] = y_parent;
            rank[y_parent]++;
        }
    }
    public static String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        rank = new int[n];
        for(int i = 0 ; i < n ; i++)
            parent[i] = i;
        for(List<Integer> p : pairs)
            Union(p.get(0), p.get(1));
        Map<Integer, List<Integer>> mp = new HashMap<>();
        for(int i = 0 ; i < n ; i++)
            mp.computeIfAbsent(find(i), k -> new ArrayList<>()).add(i);
        char[] res = s.toCharArray();
        for(List<Integer> indices : mp.values()){
            char[] chars = new char[indices.size()];
            for(int k = 0 ; k < indices.size() ; k++)
                chars[k] = s.charAt(indices.get(k));
            Arrays.sort(chars);
            for(int k = 0 ; k < indices.size() ; k++)
                res[indices.get(k)] = chars[k];
        }
        return new String(res);
    }
    public static void main(String[] args) {
        String s = "dcab";
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();
        list1.add(0);
        list1.add(3);
        list2.add(1);
        list2.add(2);
        list.add(list1);
        list.add(list2);
        System.out.println(smallestStringWithSwaps(s, list));
    }
}
