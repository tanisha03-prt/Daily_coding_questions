package backtracking;

import java.util.ArrayList;
import java.util.List;

public class subsets {
    public List<List<Integer>> subsetsPrint(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        solve(0,ans,curr,nums);
        return ans;
    }
    private void solve(int idx, List<List<Integer>> ans, List<Integer> curr, int[] nums){
        if(idx == nums.length){
            ans.add(new ArrayList<>(curr));
            return;
        }
        curr.add(nums[idx]);
        solve(idx+1,ans,curr,nums);
        curr.remove(curr.size()-1);
        solve(idx+1,ans,curr,nums);
    }
}
