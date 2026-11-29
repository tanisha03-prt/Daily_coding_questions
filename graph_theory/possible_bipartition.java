package graph_theory;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class possible_bipartition {
    public boolean possibleBipartition(int n, int[][] dislikes) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0; i<=n; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] d : dislikes){
            adj.get(d[0]).add(d[1]);
            adj.get(d[1]).add(d[0]);
        }
        int[] color = new int[n+1];
        Arrays.fill(color,-1);
        for(int i=1; i<=n; i++){
            if(color[i] == -1){
                if(!bfs(i,adj,color)){
                    return false;
                }
            }
        }
        return true;
    }
    private boolean bfs(int start, ArrayList<ArrayList<Integer>> adj, int[] color){
        Queue<Integer> q = new LinkedList<>();
        q.offer(start);
        color[start] = 0;
        while(!q.isEmpty()){
            int curr = q.poll();
            for(int neighbour : adj.get(curr)){
                if(color[neighbour] == -1){
                    color[neighbour] = 1 - color[curr];
                    q.offer(neighbour);
                }else if(color[neighbour] == color[curr]){
                    return false;
                }
            }
        }
        return true;
    }
}
