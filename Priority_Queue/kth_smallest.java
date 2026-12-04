package Priority_Queue;

import java.util.Collections;
import java.util.PriorityQueue;

public class kth_smallest {
    public int kthSmallest(int[] arr, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i : arr){
            pq.add(i);
            if(pq.size() > k){
                pq.poll();
            }
        }
        return pq.peek();
    }
}
