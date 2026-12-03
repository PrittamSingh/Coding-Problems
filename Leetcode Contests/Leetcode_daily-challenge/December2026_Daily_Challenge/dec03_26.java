import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class dec03_26 {
    public static int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for(int i = 0 ; i < n ; i++){
            if(group[i] == -1){
                group[i] = m++;
            }
        }
        Map<Integer, List<Integer>> itemGraph = new HashMap<>();
        int[] itemIndegree = new int[n];
        for(int i = 0 ; i < n ; ++i){
            itemGraph.put(i, new ArrayList<>());
        }
        Map<Integer, List<Integer>> groupGraph = new HashMap<>();
        int[] groupIndegree = new int[m];
        for(int i = 0 ; i < m ; ++i){
            groupGraph.put(i, new ArrayList<>());
        }
        for(int i = 0 ; i < n ; i++){
            for(int prev : beforeItems.get(i)){
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;
                if(group[i] != group[prev]){
                    int prevItemGroup = group[prev];
                    int currItemGroup = group[i];
                    groupGraph.get(prevItemGroup).add(currItemGroup);
                    groupIndegree[currItemGroup]++;
                }
            }
        }
        List<Integer> itemOrder  = topoSort(itemGraph, itemIndegree);
        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree);
        Map<Integer, List<Integer>> groupToItemsInOrder = new HashMap<>();
        for(Integer item : itemOrder){
            int itemGroup = group[item];
            groupToItemsInOrder.computeIfAbsent(itemGroup, k -> new ArrayList<>()).add(item);
        }
        List<Integer> answerList = new ArrayList<>();
        for(int groupIndex : groupOrder){
            answerList.addAll(groupToItemsInOrder.getOrDefault(groupIndex, new ArrayList<>()));
        }
        return answerList.stream().mapToInt(Integer::intValue).toArray();
    }
    public static List<Integer> topoSort(Map<Integer, List<Integer>> adj, int[] indegree) {   
        Queue<Integer> que = new LinkedList<>();
        for(int i = 0 ; i<indegree.length ; i++){
            if(indegree[i] == 0){
                que.add(i);
            }
        }
        List<Integer> result = new ArrayList<>();
        while(!que.isEmpty()){
            Integer curr = que.remove();
            result.add(curr);
            for(Integer v : adj.get(curr)){
                indegree[v]--;
                if(indegree[v] == 0){
                    que.add(v);
                }
            }
        }
        return result.size() == adj.size() ? result : new ArrayList<>();
    }
    public static void main(String[] args) {
        int n = 8, m = 2;
        int[] group = {-1,-1,1,0,0,1,0,-1};
        List<List<Integer>> beforeItems = new ArrayList<>();
        List<Integer> list1 = new ArrayList<>();
        beforeItems.add(list1);
        List<Integer> list2 = new ArrayList<>();
        list2.add(5);
        List<Integer> list3 = new ArrayList<>();
        list3.add(5);
        List<Integer> list4 = new ArrayList<>();
        list4.add(6);
        List<Integer> list5 = new ArrayList<>();
        list5.add(3);
        list5.add(6);
        List<Integer> list6 = new ArrayList<>();
        List<Integer> list7 = new ArrayList<>();
        List<Integer> list8 = new ArrayList<>();
        beforeItems.add(list2);
        beforeItems.add(list3);
        beforeItems.add(list4);
        beforeItems.add(list5);
        beforeItems.add(list6);
        beforeItems.add(list7);
        beforeItems.add(list8);
        System.out.println(Arrays.toString(sortItems(n, m, group, beforeItems)));
    }
}
