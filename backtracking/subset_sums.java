package backtracking;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class subset_sums {
    public ArrayList<Integer> subsetSums(int[] arr) {
        ArrayList<Integer> ans = new ArrayList<>();
        solve(0,arr,ans,0);
        Collections.sort(ans);
        return ans;
    }
    private void solve(int idx, int[] arr, List<Integer> ans, int sum){
       if(idx == arr.length){
           ans.add(sum);
           return;
       }
       solve(idx+1, arr, ans, sum + arr[idx]);
       solve(idx+1, arr, ans, sum);
    }
}
