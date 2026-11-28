package graph_theory;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class keys_and_rooms {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        Queue<Integer> q = new LinkedList<>();
        boolean[] vis = new boolean[rooms.size()];
        q.add(0);
        vis[0] = true;
        while(!q.isEmpty()){
            int curr = q.poll();
            for(int key : rooms.get(curr)){
                if(!vis[key]){
                    vis[key] = true;
                    q.offer(key);
                }
            }
        }
        for (boolean v : vis) {
            if (!v) {
                return false; 
            }
        }
        return true;
    }
}
