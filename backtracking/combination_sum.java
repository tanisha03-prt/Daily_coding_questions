package backtracking;

import java.util.ArrayList;
import java.util.List;

public class combination_sum {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> ds = new ArrayList<>();
        solve(0,candidates,target,ds,ans);
        return ans;
    }
    private void solve(int idx, int[] candidates, int target, List<Integer> ds, List<List<Integer>> ans){
            if(target == 0){
                ans.add(new ArrayList<>(ds));
                return;
            }
            if(idx == candidates.length){
                return;
            }
        if(candidates[idx] <= target){
        ds.add(candidates[idx]);
        solve(idx,candidates,target - candidates[idx],ds,ans);
        ds.remove(ds.size()-1);
        }
        solve(idx+1,candidates,target,ds,ans);
    }
}
